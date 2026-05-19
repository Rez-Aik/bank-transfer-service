package com.bank.transfer.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.bank.transfer.util.KafkaTestConstants.EXPECTED_PARTITIONS;
import static com.bank.transfer.util.KafkaTestConstants.EXPECTED_REPLICATION;
import static com.bank.transfer.util.KafkaTopics.ACCOUNT_DETAILS_RESULT;
import static com.bank.transfer.util.KafkaTopics.ACCOUNT_DETAILS_SYNC;
import static com.bank.transfer.util.KafkaTopics.ACCOUNT_TRANSFER;
import static com.bank.transfer.util.KafkaTopics.ANTIFRAUD_REQUEST;
import static com.bank.transfer.util.KafkaTopics.ANTIFRAUD_RESULT;
import static com.bank.transfer.util.KafkaTopics.AUDIT_IN;
import static com.bank.transfer.util.KafkaTopics.AUDIT_OUT;
import static com.bank.transfer.util.KafkaTopics.CARD_TRANSFER;
import static com.bank.transfer.util.KafkaTopics.PHONE_TRANSFER;
import static org.assertj.core.api.Assertions.assertThat;

class KafkaTopicConfigTest {

    private List<NewTopic> kafkaTopics;

    @BeforeEach
    void setUp() {
        kafkaTopics = new KafkaTopicConfig().kafkaTopics();
    }

    @Test
    void shouldReturnNineTopicsWithCorrectNamesAndConfigs() {
        Set<String> expectedNames = Set.of(
                ACCOUNT_TRANSFER,
                CARD_TRANSFER,
                PHONE_TRANSFER,
                ANTIFRAUD_REQUEST,
                ANTIFRAUD_RESULT,
                AUDIT_OUT,
                AUDIT_IN,
                ACCOUNT_DETAILS_SYNC,
                ACCOUNT_DETAILS_RESULT
        );

        assertThat(kafkaTopics)
                .extracting(NewTopic::name)
                .containsExactlyInAnyOrderElementsOf(expectedNames);

        assertThat(kafkaTopics)
                .allSatisfy(topic -> {
                    assertThat(topic.numPartitions())
                            .as("Topic %s should have 1 partition", topic.name())
                            .isEqualTo(EXPECTED_PARTITIONS);

                    assertThat(topic.replicationFactor())
                            .as("Topic %s should have replication factor 1", topic.name())
                            .isEqualTo(EXPECTED_REPLICATION);
                });
    }
}
