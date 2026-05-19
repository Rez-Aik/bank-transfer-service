package com.bank.transfer.kafka.producer;

import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.util.KafkaTopics;
import com.bank.transfer.util.TransferAntifraudRequest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.List;

import static com.bank.transfer.util.DataClassTest.TRANSFER_ANTIFRAUD_REQUEST;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class TransferProducerTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private TransferProducer transferProducer;

    @Captor
    private ArgumentCaptor<String> topicCaptor;
    @Captor
    private ArgumentCaptor<Object> payloadCaptor;

    @Test
    void sendToAntifraud_shouldSendRequestToCorrectTopic() {
        TransferAntifraudRequest request = TRANSFER_ANTIFRAUD_REQUEST;
        transferProducer.sendToAntifraud(request);
        verify(kafkaTemplate).send(topicCaptor.capture(), payloadCaptor.capture());
        assertSame(KafkaTopics.ANTIFRAUD_REQUEST, topicCaptor.getValue());
        assertSame(request, payloadCaptor.getValue());
    }

    @Test
    void sendAccountResults_shouldSendListOfAccountsToCorrectTopic() {
        AccountDetailsDto account1 = new AccountDetailsDto();
        AccountDetailsDto account2 = new AccountDetailsDto();
        List<AccountDetailsDto> accounts = List.of(account1, account2);
        transferProducer.sendAccountResults(accounts);
        verify(kafkaTemplate).send(topicCaptor.capture(), payloadCaptor.capture());
        assertSame (KafkaTopics.ACCOUNT_DETAILS_RESULT, topicCaptor.getValue());
        assertSame (accounts, payloadCaptor.getValue());
    }
}
