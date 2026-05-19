package com.bank.transfer.kafka.config;

import org.apache.kafka.clients.producer.ProducerConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.List;
import java.util.Map;

import static com.bank.transfer.util.KafkaTestConstants.BOOTSTRAP_SERVERS;
import static com.bank.transfer.util.KafkaTestConstants.KEY_SERIALIZER;
import static com.bank.transfer.util.KafkaTestConstants.VALUE_SERIALIZER;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class KafkaProducerConfigTest {

    @Mock
    private KafkaProperties kafkaProperties;

    @Mock
    private KafkaProperties.Producer producerProperties;

    @Test
    void producerFactory_shouldHaveCorrectConfiguration() {
        // Arrange
        when(kafkaProperties.getBootstrapServers()).thenReturn(List.of(BOOTSTRAP_SERVERS));
        when(kafkaProperties.getProducer()).thenReturn(producerProperties);
        when(producerProperties.getKeySerializer()).thenAnswer(inv -> KEY_SERIALIZER);
        when(producerProperties.getValueSerializer()).thenAnswer(inv -> VALUE_SERIALIZER);

        KafkaProducerConfig config = new KafkaProducerConfig(kafkaProperties);
        var producerFactory = config.producerFactory();

        Map<String, Object> configs = producerFactory.getConfigurationProperties();
        assertThat(configs)
                .containsEntry(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, BOOTSTRAP_SERVERS)
                .containsEntry(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, KEY_SERIALIZER)
                .containsEntry(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, VALUE_SERIALIZER);
    }

    @Test
    void kafkaTemplate_shouldUseProducerFactory() {
        when(kafkaProperties.getBootstrapServers()).thenReturn(List.of(BOOTSTRAP_SERVERS));
        when(kafkaProperties.getProducer()).thenReturn(producerProperties);
        when(producerProperties.getKeySerializer()).thenAnswer(inv -> KEY_SERIALIZER);
        when(producerProperties.getValueSerializer()).thenAnswer(inv -> VALUE_SERIALIZER);

        KafkaProducerConfig config = new KafkaProducerConfig(kafkaProperties);
        KafkaTemplate<String, Object> kafkaTemplate = config.kafkaTemplate();

        assertThat(kafkaTemplate).isNotNull();
        assertThat(kafkaTemplate.getProducerFactory())
                .isInstanceOf(DefaultKafkaProducerFactory.class);
    }
}
