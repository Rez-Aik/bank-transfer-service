package com.bank.transfer.kafka.consumer;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.service.TransferService;
import com.bank.transfer.util.TransferAntifraudResponse;
import com.bank.transfer.util.TransferEventType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.bank.transfer.util.DataClassTest.ANTIFRAUD_RESPONSE_ID;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class TransferConsumerTest {

    @Mock
    private TransferService transferService;

    @InjectMocks
    private TransferConsumer transferConsumer;

    @Captor
    private ArgumentCaptor<AccountTransferDto> accountDtoCaptor;
    @Captor
    private ArgumentCaptor<CardTransferDto> cardDtoCaptor;
    @Captor
    private ArgumentCaptor<PhoneTransferDto> phoneDtoCaptor;

    @Test
    void consumeAccountTransfer_ShouldDelegateToService() {
        AccountTransferDto dto = new AccountTransferDto();

        transferConsumer.consumeAccountTransfer(dto);

        verify(transferService).processAccountTransfer(accountDtoCaptor.capture());
        assertSame(dto, accountDtoCaptor.getValue());
    }

    @Test
    void consumeCardTransfer_ShouldDelegateToService() {
        CardTransferDto dto = new CardTransferDto();

        transferConsumer.consumeCardTransfer(dto);

        verify(transferService).processCardTransfer(cardDtoCaptor.capture());
        assertSame(dto, cardDtoCaptor.getValue());
    }

    @Test
    void consumePhoneTransfer_ShouldDelegateToService() {
        PhoneTransferDto dto = new PhoneTransferDto();

        transferConsumer.consumePhoneTransfer(dto);

        verify(transferService).processPhoneTransfer(phoneDtoCaptor.capture());
        assertSame(dto, phoneDtoCaptor.getValue());
    }

    @Test
    void consumeAntifraudResult_ShouldFinalizeTransfer() {
        TransferAntifraudResponse response = new TransferAntifraudResponse();
        response.setId(ANTIFRAUD_RESPONSE_ID);
        response.setTransferType(TransferEventType.ACCOUNT_TRANSFER);
        response.setApproved(true);

        transferConsumer.consumeAntifraudResult(response);

        verify(transferService)
                .finalizeTransfer(ANTIFRAUD_RESPONSE_ID, TransferEventType.ACCOUNT_TRANSFER, true);
    }
}
