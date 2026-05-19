package com.bank.transfer.kafka.consumer;


import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.model.Audit;
import com.bank.transfer.repository.AuditRepository;
import com.bank.transfer.util.KafkaTopics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditConsumer {
    private final AuditRepository auditRepository;
    private final AuditMapper auditMapper;

    @KafkaListener(topics = KafkaTopics.AUDIT_IN,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.dto.AuditDto"
            }
    )
    public void consumeAuditLog(AuditDto dto) {
        log.info("Received audit log from history: {}", dto);
        final Audit audit = auditMapper.dtoToEntity(dto);
        auditRepository.save(audit);
    }
}
