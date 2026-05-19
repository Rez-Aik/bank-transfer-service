package com.bank.transfer.service;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.mapper.AccountTransferMapper;
import com.bank.transfer.mapper.CardTransferMapper;
import com.bank.transfer.mapper.PhoneTransferMapper;
import com.bank.transfer.model.AccountTransfer;
import com.bank.transfer.model.CardTransfer;
import com.bank.transfer.model.PhoneTransfer;
import com.bank.transfer.repository.AccountTransferRepository;
import com.bank.transfer.repository.CardTransferRepository;
import com.bank.transfer.repository.PhoneTransferRepository;
import com.bank.transfer.util.TransferEventType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static com.bank.transfer.util.DataClassTest.TEST_TRANSFER_ID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferPayloadResolverImplTest {

    @Mock
    private AccountTransferRepository accountRepo;
    @Mock
    private CardTransferRepository cardRepo;
    @Mock
    private PhoneTransferRepository phoneRepo;
    @Mock
    private AccountTransferMapper accountMapper;
    @Mock
    private CardTransferMapper cardMapper;
    @Mock
    private PhoneTransferMapper phoneMapper;

    @InjectMocks
    private TransferPayloadResolverImpl resolver;

    @Test
    void resolvePayload_accountTransfer_shouldReturnDto() {
        AccountTransfer entity = new AccountTransfer();
        AccountTransferDto dto = new AccountTransferDto();

        when(accountRepo.findById(TEST_TRANSFER_ID)).thenReturn(Optional.of(entity));
        when(accountMapper.entityToDto(entity)).thenReturn(dto);

        Object result = resolver.resolvePayload(TEST_TRANSFER_ID, TransferEventType.ACCOUNT_TRANSFER);

        assertThat(result).isEqualTo(dto);
        verify(accountRepo).findById(TEST_TRANSFER_ID);
        verify(accountMapper).entityToDto(entity);
    }

    @Test
    void resolvePayload_cardTransfer_shouldReturnDto() {
        CardTransfer entity = new CardTransfer();
        CardTransferDto dto = new CardTransferDto();

        when(cardRepo.findById(TEST_TRANSFER_ID)).thenReturn(Optional.of(entity));
        when(cardMapper.entityToDto(entity)).thenReturn(dto);

        Object result = resolver.resolvePayload(TEST_TRANSFER_ID, TransferEventType.CARD_TRANSFER);

        assertThat(result).isEqualTo(dto);
        verify(cardRepo).findById(TEST_TRANSFER_ID);
        verify(cardMapper).entityToDto(entity);
    }

    @Test
    void resolvePayload_phoneTransfer_shouldReturnDto() {
        PhoneTransfer entity = new PhoneTransfer();
        PhoneTransferDto dto = new PhoneTransferDto();

        when(phoneRepo.findById(TEST_TRANSFER_ID)).thenReturn(Optional.of(entity));
        when(phoneMapper.entityToDto(entity)).thenReturn(dto);

        Object result = resolver.resolvePayload(TEST_TRANSFER_ID, TransferEventType.PHONE_TRANSFER);

        assertThat(result).isEqualTo(dto);
        verify(phoneRepo).findById(TEST_TRANSFER_ID);
        verify(phoneMapper).entityToDto(entity);
    }

    @Test
    void resolvePayload_notFound_shouldReturnNull() {
        when(accountRepo.findById(TEST_TRANSFER_ID)).thenReturn(Optional.empty());

        Object result = resolver.resolvePayload(TEST_TRANSFER_ID, TransferEventType.ACCOUNT_TRANSFER);

        assertThat(result).isNull();
        verify(accountRepo).findById(TEST_TRANSFER_ID);
        verifyNoInteractions(accountMapper, cardMapper, phoneMapper);
    }
}
