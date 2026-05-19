package com.bank.transfer.kafka.producer;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.util.KafkaTopics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendAuditLog(AuditDto auditDto) {
        kafkaTemplate.send(KafkaTopics.AUDIT_OUT, auditDto);
        log.info("Sent audit to history topic: {}", auditDto);
    }
}
