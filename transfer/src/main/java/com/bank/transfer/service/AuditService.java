package com.bank.transfer.service;

import com.bank.transfer.dto.AuditDto;

import java.util.List;

public interface AuditService {
    List<AuditDto> getAuditLogs();
    void createAudit(Object payload, String operationType);
    void updateAudit(Object payload, Long entityId, String operationType);
}
