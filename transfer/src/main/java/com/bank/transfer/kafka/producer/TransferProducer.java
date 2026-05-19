package com.bank.transfer.kafka.producer;

import com.bank.transfer.dto.AccountDetailsDto;
import com.bank.transfer.util.KafkaTopics;
import com.bank.transfer.util.TransferAntifraudRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class TransferProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendToAntifraud(TransferAntifraudRequest request) {
        kafkaTemplate.send(KafkaTopics.ANTIFRAUD_REQUEST, request);
        log.info("Sent antifraud request: {}", request);
    }

//    public void sendAccountResult(AccountDetailsDto accountDetailsDto) {
//        kafkaTemplate.send(KafkaTopics.ACCOUNT_DETAILS_RESULT, accountDetailsDto);
//        log.info("Sent account result: {}", accountDetailsDto);
//    }

    public void sendAccountResults(List<AccountDetailsDto> accounts) {
        kafkaTemplate.send(KafkaTopics.ACCOUNT_DETAILS_RESULT, accounts);
        log.info("Sent account result: {}", accounts);
    }
}
