package com.bank.transfer.kafka.consumer;

import com.bank.transfer.service.AccountDetailsStorage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.bank.transfer.util.DataClassTest.ACCOUNT_DETAILS_DTO;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AccountDetailsConsumerTest {

    @Mock
    private AccountDetailsStorage storage;

    @InjectMocks
    private AccountDetailsConsumer consumer;

    @Test
    void consumeAccountDetails_shouldStoreDto() {
        consumer.consumeAccountDetails(ACCOUNT_DETAILS_DTO);
        verify(storage).save(ACCOUNT_DETAILS_DTO);
    }
}
