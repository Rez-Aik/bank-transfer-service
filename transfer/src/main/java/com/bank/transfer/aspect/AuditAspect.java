package com.bank.transfer.aspect;

import com.bank.transfer.service.AuditService;
import com.bank.transfer.service.TransferPayloadResolver;
import com.bank.transfer.util.AuditResultHolder;
import com.bank.transfer.util.TransferEventType;
import com.bank.transfer.util.TransferMethodOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

import static com.bank.transfer.util.ValidationConstants.FINALIZE_TRANSFER;


@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditAspect {
    private final AuditService auditService;
    private final TransferPayloadResolver payloadResolver;

    @AfterReturning(
            pointcut = "execution(* com.bank.transfer.service.TransferService.*(..))",
            returning = "result"
    )
    public void auditTransferMethods(JoinPoint joinPoint, Object result) {
        final String method = joinPoint.getSignature().getName();
        final Object[] args = joinPoint.getArgs();

        final String operationType = resolveOperationType(method);
        final Object payload;

        if (FINALIZE_TRANSFER.equals(method)) {
            if (args.length < 2 ||
                    !(args[0] instanceof Long id) ||
                    !(args[1] instanceof TransferEventType transferType)) {
                log.error("[AUDIT-AOP] Invalid args for finalizeTransfer: {}", Arrays.toString(args));
                throw new IllegalArgumentException("Expected (Long, TransferEventType) for finalizeTransfer");
            }

            payload = payloadResolver.resolvePayload(id, transferType);

            if (payload == null) {
                log.warn("[AUDIT-AOP] Could not find entity for audit. transferType={}, id={}", transferType, id);
                return;
            }
        } else {
            payload = args.length > 0 ? args[0] : null;
        }

        log.info("[AUDIT-AOP] method={}, operationType={}, payload={}", method, operationType, payload);
        auditService.createAudit(payload, operationType);

        AuditResultHolder.clear();
    }

    private String resolveOperationType(String method) {
        if (FINALIZE_TRANSFER.equals(method)) {
            return Optional.ofNullable(AuditResultHolder.get()).orElse("FINALIZED_UNKNOWN");
        }

        return Arrays.stream(TransferMethodOperation.values())
                .filter(e -> e.getMethodName().equals(method))
                .map(TransferMethodOperation::getOperation)
                .findFirst()
                .orElseGet(() -> {
                    log.warn("[AUDIT-AOP] Unknown method for operation type: {}", method);
                    return "UNKNOWN_OPERATION";
                });
    }
}
