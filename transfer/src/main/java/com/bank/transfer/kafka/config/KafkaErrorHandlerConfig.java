package com.bank.transfer.kafka.config;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.listener.CommonErrorHandler;
import org.springframework.kafka.listener.ConsumerRecordRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
@Slf4j
public class KafkaErrorHandlerConfig {
    private static final long RETRY_INTERVAL_MILLIS = 1000L;
    private static final long MAX_RETRY_ATTEMPTS = 3L;

    @Bean
    public CommonErrorHandler errorHandler() {
        return buildDefaultErrorHandler();
    }

    private DefaultErrorHandler buildDefaultErrorHandler() {
        final ConsumerRecordRecoverer recoverer = createRecoverer();
        final FixedBackOff backOff = createBackOff();
        final DefaultErrorHandler handler = new DefaultErrorHandler(recoverer, backOff);

        addNonRetryableExceptions(handler);
        setRetryListener(handler);

        return handler;
    }

    private ConsumerRecordRecoverer createRecoverer() {
        return (rec, ex) -> log.error(
                "[KAFKA-RECOVERY] Processing failed after retries. " +
                        "Topic={}, Partition={}, Offset={}, Payload={}, ExceptionType={}, Message={}",
                rec.topic(), rec.partition(), rec.offset(),
                rec.value(),
                ex.getClass().getSimpleName(), ex.getMessage()
        );
    }

    private FixedBackOff createBackOff() {
        return new FixedBackOff(RETRY_INTERVAL_MILLIS, MAX_RETRY_ATTEMPTS);
    }

    private void addNonRetryableExceptions(DefaultErrorHandler handler) {
        handler.addNotRetryableExceptions(
                IllegalArgumentException.class,
                EntityNotFoundException.class,
                ValidationException.class,
                DataIntegrityViolationException.class
        );
    }

    private void setRetryListener(DefaultErrorHandler handler) {
        handler.setRetryListeners((rec, ex, attempt) -> log.warn(
                "[KAFKA-RETRY] Retry #{} failed. Topic={}, Partition={}, Offset={}, Payload={}, Exception={}",
                attempt,
                rec.topic(), rec.partition(), rec.offset(),
                rec.value(),
                ex.getMessage()
        ));
    }
}
