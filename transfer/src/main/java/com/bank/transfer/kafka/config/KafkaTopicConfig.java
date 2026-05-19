package com.bank.transfer.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

import static com.bank.transfer.util.KafkaTopics.ACCOUNT_DETAILS_RESULT;
import static com.bank.transfer.util.KafkaTopics.ACCOUNT_DETAILS_SYNC;
import static com.bank.transfer.util.KafkaTopics.ACCOUNT_TRANSFER;
import static com.bank.transfer.util.KafkaTopics.ANTIFRAUD_REQUEST;
import static com.bank.transfer.util.KafkaTopics.ANTIFRAUD_RESULT;
import static com.bank.transfer.util.KafkaTopics.AUDIT_IN;
import static com.bank.transfer.util.KafkaTopics.AUDIT_OUT;
import static com.bank.transfer.util.KafkaTopics.CARD_TRANSFER;
import static com.bank.transfer.util.KafkaTopics.PHONE_TRANSFER;

@Configuration
public class KafkaTopicConfig {

    private static final int PARTITIONS = 1;
    private static final short REPLICATION_FACTOR = 1;

    @Bean
    public List<NewTopic> kafkaTopics() {
        return List.of(
                buildTopic(ACCOUNT_TRANSFER),
                buildTopic(CARD_TRANSFER),
                buildTopic(PHONE_TRANSFER),
                buildTopic(ANTIFRAUD_REQUEST),
                buildTopic(ANTIFRAUD_RESULT),
                buildTopic(AUDIT_OUT),
                buildTopic(AUDIT_IN),
                buildTopic(ACCOUNT_DETAILS_SYNC),
                buildTopic(ACCOUNT_DETAILS_RESULT)
        );
    }

    private NewTopic buildTopic(String name) {
        return new NewTopic(name, PARTITIONS, REPLICATION_FACTOR);
    }
}
