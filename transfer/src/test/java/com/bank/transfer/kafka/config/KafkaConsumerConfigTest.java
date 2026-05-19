package com.bank.transfer.kafka.config;

import com.bank.transfer.util.KafkaTestFactory;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.CommonErrorHandler;

import java.util.List;
import java.util.Map;

import static com.bank.transfer.util.KafkaTestConstants.BOOTSTRAP_SERVERS;
import static com.bank.transfer.util.KafkaTestConstants.CONSUMER_GROUP_ID;
import static com.bank.transfer.util.KafkaTestConstants.KEY_DESERIALIZER;
import static com.bank.transfer.util.KafkaTestConstants.OFFSET_RESET_EARLIEST;
import static com.bank.transfer.util.KafkaTestConstants.VALUE_DESERIALIZER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KafkaConsumerConfigTest {

    @Mock
    private KafkaProperties kafkaProperties;

    @Mock
    private KafkaProperties.Consumer consumerProperties;

    @Mock
    private CommonErrorHandler commonErrorHandler;

    @InjectMocks
    private KafkaConsumerConfig kafkaConsumerConfig;

    @Test
    void consumerFactory_shouldHaveCorrectConfiguration() {
        when(kafkaProperties.getBootstrapServers()).thenReturn(List.of(BOOTSTRAP_SERVERS));
        when(kafkaProperties.getConsumer()).thenReturn(consumerProperties);
        when(consumerProperties.getGroupId()).thenReturn(CONSUMER_GROUP_ID);
        when(consumerProperties.getAutoOffsetReset()).thenReturn(OFFSET_RESET_EARLIEST);
        when(consumerProperties.getKeyDeserializer()).thenAnswer(inv -> KEY_DESERIALIZER);
        when(consumerProperties.getValueDeserializer()).thenAnswer(inv -> VALUE_DESERIALIZER);

        ConsumerFactory<String, Object> consumerFactory = kafkaConsumerConfig.consumerFactory();

        assertThat(consumerFactory).isInstanceOf(DefaultKafkaConsumerFactory.class);

        Map<String, Object> configs = consumerFactory.getConfigurationProperties();
        assertThat(configs)
                .containsEntry(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS)
                .containsEntry(ConsumerConfig.GROUP_ID_CONFIG, CONSUMER_GROUP_ID)
                .containsEntry(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, OFFSET_RESET_EARLIEST)
                .containsEntry(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, KEY_DESERIALIZER)
                .containsEntry(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, VALUE_DESERIALIZER);
    }

    @Test
    void kafkaListenerContainerFactory_shouldBeProperlyConfigured() {
        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                kafkaConsumerConfig.kafkaListenerContainerFactory(
                        KafkaTestFactory.createConsumerFactory(),
                        commonErrorHandler
                );

        assertThat(factory).isNotNull();
        assertThat(factory.getConsumerFactory())
                .isNotNull()
                .isInstanceOf(ConsumerFactory.class);
    }
}
