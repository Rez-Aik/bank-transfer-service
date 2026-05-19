package com.bank.transfer.service;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.kafka.producer.AuditProducer;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.model.Audit;
import com.bank.transfer.repository.AuditRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static com.bank.transfer.util.ValidationConstants.SYSTEM_USER;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuditServiceImpl implements AuditService {

    private final AuditRepository auditRepository;
    private final AuditMapper auditMapper;
    private final AuditProducer auditProducer;
    private final ObjectMapper objectMapper;

    @Override
    public List<AuditDto> getAuditLogs() {
        return auditRepository.findAll().stream()
                .map(auditMapper::entityToDto)
                .toList();
    }

    @Override
    public void createAudit(Object payload, String operationType) {
        final Audit audit = new Audit();
        audit.setEntityType(payload.getClass().getSimpleName());
        audit.setOperationType(operationType);
        audit.setCreatedBy(SYSTEM_USER);
        audit.setCreatedAt(LocalDateTime.now());
        audit.setEntityJson(toJson(payload));

        auditRepository.save(audit);
        auditProducer.sendAuditLog(auditMapper.entityToDto(audit));
        log.info("Audit created and sent to history with id: {}", audit.getId());
    }

    @Override
    public void updateAudit(Object payload, Long id, String operationType) {
        final Audit audit = auditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Audit not found by Id: " + id));

        audit.setModifiedBy(SYSTEM_USER);
        audit.setModifiedAt(LocalDateTime.now());
        audit.setOperationType(operationType);
        audit.setNewEntityJson(toJson(payload));

        auditRepository.save(audit);

        auditProducer.sendAuditLog(auditMapper.entityToDto(audit));

        log.info("Audit updated and sent to history with id: {}", audit.getId());
    }

    private String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            log.error("Failed to serialize object to JSON", e);
            return "serialization_error";
        }
    }
}
