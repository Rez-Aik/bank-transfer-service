package com.bank.transfer.service;

import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.kafka.producer.TransferProducer;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.model.AccountTransfer;
import com.bank.transfer.model.CardTransfer;
import com.bank.transfer.model.PhoneTransfer;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.repository.CardTransferRepository;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.util.AuditResultHolder;
import com.bank.transfer.util.DataClassTest;
import com.bank.transfer.util.TestFactory;
import com.bank.transfer.util.TransferAntifraudRequest;
import com.bank.transfer.util.TransferEventType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceImplTest {

    @InjectMocks
    private TransferServiceImpl transferService;

    @Mock
    private AccountTransferRepository accountTransferRepository;
    @Mock
    private CardTransferRepository cardTransferRepository;
    @Mock
    private PhoneTransferRepository phoneTransferRepository;
    @Mock
    private AccountTransferMapper accountTransferMapper;
    @Mock
    private CardTransferMapper cardTransferMapper;
    @Mock
    private PhoneTransferMapper phoneTransferMapper;
    @Mock
    private TransferProducer transferProducer;
    @Mock
    private AccountDetailsStorage storage;

    @AfterEach
    void clearThreadLocal() {
        AuditResultHolder.clear();
    }

    @Test
    void processAccountTransfer_Success() {
        AccountTransferDto dto = TestFactory.createAccountTransferDto();
        AccountTransfer entity = new AccountTransfer();
        AccountTransfer savedEntity = TestFactory.createAccountTransfer(DataClassTest.TEST_ID);

        when(accountTransferMapper.dtoToEntity(dto)).thenReturn(entity);
        when(accountTransferRepository.save(entity)).thenReturn(savedEntity);

        transferService.processAccountTransfer(dto);

        verify(accountTransferRepository).save(entity);
        verify(transferProducer).sendToAntifraud(any(TransferAntifraudRequest.class));
    }

    @ParameterizedTest
    @EnumSource(TransferEventType.class)
    void finalizeTransfer_Antifraud_Accepted(TransferEventType type) {
        AccountDetailsDto sender = TestFactory.createAccountDetailsDto(
                DataClassTest.TEST_ID,
                DataClassTest.TEST_AMOUNT
        );
        AccountDetailsDto recipient = TestFactory.createAccountDetailsDto(
                DataClassTest.TEST_RECIPIENT_ID,
                DataClassTest.TEST_TRANSFER_AMOUNT
        );

        switch (type) {
            case ACCOUNT_TRANSFER -> {
                AccountTransfer entity = TestFactory.createAccountTransfer(DataClassTest.TEST_ID);
                AccountTransferDto dto = TestFactory.createAccountTransferDto();
                when(accountTransferRepository.findById(DataClassTest.TEST_ID)).thenReturn(Optional.of(entity));
                when(accountTransferMapper.entityToDto(entity)).thenReturn(dto);
                when(storage.findByAccountDetailsId(dto.getAccountDetailsId())).thenReturn(Optional.of(sender));
                when(storage.findByAccountNumber(dto.getAccountNumber())).thenReturn(Optional.of(recipient));
            }
            case CARD_TRANSFER -> {
                CardTransfer entity = TestFactory.createCardTransfer(DataClassTest.TEST_ID);
                CardTransferDto dto = TestFactory.createCardTransferDto();
                when(cardTransferRepository.findById(DataClassTest.TEST_ID)).thenReturn(Optional.of(entity));
                when(cardTransferMapper.entityToDto(entity)).thenReturn(dto);
                when(storage.findByAccountDetailsId(dto.getAccountDetailsId())).thenReturn(Optional.of(sender));
                when(storage.findByCardNumber(dto.getCardNumber())).thenReturn(Optional.of(recipient));
            }
            case PHONE_TRANSFER -> {
                PhoneTransfer entity = TestFactory.createPhoneTransfer(DataClassTest.TEST_ID);
                PhoneTransferDto dto = TestFactory.createPhoneTransferDto();
                when(phoneTransferRepository.findById(DataClassTest.TEST_ID)).thenReturn(Optional.of(entity));
                when(phoneTransferMapper.entityToDto(entity)).thenReturn(dto);
                when(storage.findByAccountDetailsId(dto.getAccountDetailsId())).thenReturn(Optional.of(sender));
                when(storage.findByPhoneNumber(dto.getPhoneNumber())).thenReturn(Optional.of(recipient));

            }
        }

        transferService.finalizeTransfer(DataClassTest.TEST_ID, type, true);

        assertEquals(DataClassTest.AUDIT_SUCCESS, AuditResultHolder.get());
        verify(transferProducer).sendAccountResults(any());
    }

    @Test
    void finalizeTransfer_Antifraud_Rejected() {
        transferService.finalizeTransfer(
                DataClassTest.TEST_ID,
                TransferEventType.CARD_TRANSFER,
                false
        );

        assertEquals(DataClassTest.AUDIT_REJECTED, AuditResultHolder.get());
        verifyNoInteractions(phoneTransferRepository);
    }
}
