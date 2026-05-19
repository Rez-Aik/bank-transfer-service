package com.bank.transfer.kafka.producer;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.util.KafkaTopics;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AuditProducerTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @InjectMocks
    private AuditProducer auditProducer;

    @Captor
    private ArgumentCaptor<String> topicCaptor;
    @Captor
    private ArgumentCaptor<Object> messageCaptor;

    @Test
    void sendAuditLog_shouldSendAuditDtoToKafkaTopic() {
        AuditDto auditDto = new AuditDto();

        auditProducer.sendAuditLog(auditDto);

        verify(kafkaTemplate).send(topicCaptor.capture(), messageCaptor.capture());

        assertSame(KafkaTopics.AUDIT_OUT, topicCaptor.getValue());
        assertSame(auditDto, messageCaptor.getValue());
    }
}
