package com.bank.transfer.util;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

import static com.bank.transfer.util.KafkaTestConstants.BOOTSTRAP_SERVERS;
import static com.bank.transfer.util.KafkaTestConstants.KEY_SERIALIZER;
import static com.bank.transfer.util.KafkaTestConstants.VALUE_SERIALIZER;

public class KafkaTestFactory {
    public static ConsumerFactory<String, Object> createConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, KafkaTestConstants.CONSUMER_GROUP_ID);
        return new DefaultKafkaConsumerFactory<>(props);
    }
}
