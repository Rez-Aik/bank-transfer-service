package com.bank.transfer.kafka.consumer;

import com.bank.transfer.dto.AuditDto;
import com.bank.transfer.mapper.AuditMapper;
import com.bank.transfer.model.Audit;
import com.bank.transfer.repository.AuditRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuditConsumerTest {

    @Mock
    private AuditRepository auditRepository;
    @Mock
    private AuditMapper auditMapper;

    @InjectMocks
    private AuditConsumer auditConsumer;

    @Captor
    private ArgumentCaptor<AuditDto> auditDtoCaptor;
    @Captor
    private ArgumentCaptor<Audit> auditCaptor;

    @Test
    void consumeAuditLog_ShouldMapAndSaveAudit() {
        AuditDto dto = new AuditDto();
        Audit mappedAudit = new Audit();

        when(auditMapper.dtoToEntity(dto)).thenReturn(mappedAudit);

        auditConsumer.consumeAuditLog(dto);

        verify(auditMapper).dtoToEntity(auditDtoCaptor.capture());
        verify(auditRepository).save(auditCaptor.capture());

        assertSame(dto, auditDtoCaptor.getValue());
        assertSame(mappedAudit, auditCaptor.getValue());
    }
}
