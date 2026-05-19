package com.bank.transfer.kafka.consumer;

import com.bank.transfer.dto.AccountTransferDto;
import com.bank.transfer.dto.CardTransferDto;
import com.bank.transfer.dto.PhoneTransferDto;
import com.bank.transfer.service.TransferService;
import com.bank.transfer.util.KafkaTopics;
import com.bank.transfer.util.TransferAntifraudResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransferConsumer {
    private final TransferService transferService;

    @KafkaListener(topics = KafkaTopics.ACCOUNT_TRANSFER,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.dto.AccountTransferDto"
            }
    )
    public void consumeAccountTransfer(AccountTransferDto dto) {
        log.info("Received account transfer to Kafka: {}", dto);
        transferService.processAccountTransfer(dto);
    }

    @KafkaListener(topics = KafkaTopics.CARD_TRANSFER,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.dto.CardTransferDto"
            }
    )
    public void consumeCardTransfer(CardTransferDto dto) {
        log.info("Received card transfer to Kafka: {}", dto);
        transferService.processCardTransfer(dto);
    }

    @KafkaListener(topics = KafkaTopics.PHONE_TRANSFER,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.dto.PhoneTransferDto"
            }
    )
    public void consumePhoneTransfer(PhoneTransferDto dto) {
        log.info("Received Phone transfer to Kafka: {}", dto);
        transferService.processPhoneTransfer(dto);
    }

    @KafkaListener(topics = KafkaTopics.ANTIFRAUD_RESULT,
            groupId = "${spring.kafka.consumer.group-id}",
            containerFactory = "kafkaListenerContainerFactory",
            properties = {
                    "spring.json.value.default.type=com.bank.transfer.util.TransferAntifraudResponse"
            }
    )
    public void consumeAntifraudResult(TransferAntifraudResponse result) {
        log.info("Received antifraud result: {}", result);
        transferService.finalizeTransfer(result.getId(), result.getTransferType(), result.isApproved());
    }
}
