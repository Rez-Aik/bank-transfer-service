package com.bank.transfer.util;

import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;

public class KafkaTestConstants {
    public static final String BOOTSTRAP_SERVERS = "localhost:9092";
    public static final String CONSUMER_GROUP_ID = "test-group";
    public static final String OFFSET_RESET_EARLIEST = "earliest";
    public static final Class<StringDeserializer> KEY_DESERIALIZER = StringDeserializer.class;
    public static final Class<StringDeserializer> VALUE_DESERIALIZER = StringDeserializer.class;
    public static final Class<StringSerializer> KEY_SERIALIZER = StringSerializer.class;
    public static final Class<StringSerializer> VALUE_SERIALIZER = StringSerializer.class;
    public static final int EXPECTED_PARTITIONS = 1;
    public static final short EXPECTED_REPLICATION = 1;
}
