package com.bank.transfer.kafka.consumer;

import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.service.AccountDetailsStorage;
import com.bank.transfer.util.KafkaTopics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountDetailsConsumer {

    private final AccountDetailsStorage storage;

    @KafkaListener(
            topics = KafkaTopics.ACCOUNT_DETAILS_SYNC,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.dto.AccountDetailsDto"
            }
    )
    public void consumeAccountDetails(AccountDetailsDto dto) {
        log.info("Received account details: {}", dto);
        storage.save(dto);
    }
}
