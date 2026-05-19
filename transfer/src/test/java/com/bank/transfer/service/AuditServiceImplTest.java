package com.bank.transfer.service;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.kafka.producer.AuditProducer;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.model.Audit;
import com.bank.transfer.repository.AuditRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static com.bank.transfer.util.DataClassTest.NON_EXISTENT_AUDIT_ID;
import static com.bank.transfer.util.DataClassTest.SINGLE_AUDIT_EXPECTED_SIZE;
import static com.bank.transfer.util.DataClassTest.TEST_ID;
import static com.bank.transfer.util.DataClassTest.TEST_CREATE_OPERATION_TYPE;
import static com.bank.transfer.util.DataClassTest.TEST_INVALID_PAYLOAD_DATA;
import static com.bank.transfer.util.DataClassTest.TEST_NEW_PAYLOAD_DATA;
import static com.bank.transfer.util.DataClassTest.TEST_PAYLOAD_DATA;
import static com.bank.transfer.util.DataClassTest.TEST_UPDATE_OPERATION_TYPE;
import static com.bank.transfer.util.TestFactory.createTestAudit;
import static com.bank.transfer.util.TestFactory.createTestAuditDto;
import static com.bank.transfer.util.TestFactory.createTestPayload;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuditServiceImplTest {

    @InjectMocks
    private AuditServiceImpl auditService;

    @Mock
    private AuditRepository auditRepository;
    @Mock
    private AuditMapper auditMapper;
    @Mock
    private AuditProducer auditProducer;
    @Mock
    private ObjectMapper objectMapper;

    @Test
    void getAuditLogs() {
        Audit audit = createTestAudit(TEST_ID);
        AuditDto dto = createTestAuditDto();

        when(auditRepository.findAll()).thenReturn(List.of(audit));
        when(auditMapper.entityToDto(audit)).thenReturn(dto);

        List<AuditDto> result = auditService.getAuditLogs();

        assertEquals(SINGLE_AUDIT_EXPECTED_SIZE, result.size());
        verify(auditMapper).entityToDto(audit);
    }

    @Test
    void createAudit() {
        Object payload = createTestPayload(TEST_PAYLOAD_DATA);
        AuditDto dto = createTestAuditDto();

        when(auditRepository.save(any(Audit.class))).thenAnswer(invocation -> {
            Audit a = invocation.getArgument(0);
            a.setId(TEST_ID);
            return a;
        });
        when(auditMapper.entityToDto(any())).thenReturn(dto);

        auditService.createAudit(payload, TEST_CREATE_OPERATION_TYPE);

        verify(auditRepository).save(any());
        verify(auditProducer).sendAuditLog(dto);
    }

    @Test
    void updateAudit() {
        Audit existing = createTestAudit(TEST_ID);
        AuditDto dto = createTestAuditDto();
        Object payload = createTestPayload(TEST_NEW_PAYLOAD_DATA);

        when(auditRepository.findById(TEST_ID))
                .thenReturn(Optional.of(existing));
        when(auditRepository.save(existing)).thenReturn(existing);
        when(auditMapper.entityToDto(existing)).thenReturn(dto);

        auditService.updateAudit(payload, TEST_ID, TEST_UPDATE_OPERATION_TYPE);

        verify(auditRepository).findById(TEST_ID);
        verify(auditRepository).save(existing);
        verify(auditProducer).sendAuditLog(dto);
    }

    @Test
    void updateAudit_AuditNotFound() {
        when(auditRepository.findById(NON_EXISTENT_AUDIT_ID))
                .thenReturn(Optional.empty());

        Object payload = createTestPayload(TEST_INVALID_PAYLOAD_DATA);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> auditService.updateAudit(payload,
                        NON_EXISTENT_AUDIT_ID,
                        TEST_UPDATE_OPERATION_TYPE));

        assertEquals("Audit not found by Id: " + NON_EXISTENT_AUDIT_ID,
                ex.getMessage());
    }
}
