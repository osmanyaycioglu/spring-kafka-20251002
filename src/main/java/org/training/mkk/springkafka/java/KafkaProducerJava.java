package org.training.mkk.springkafka.java;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.serialization.IntegerSerializer;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;
import java.util.concurrent.Future;

public class KafkaProducerJava {
    public static void main(String[] args) {
        System.out.println("Producer Start");
        Properties propertiesLoc = new Properties();
        propertiesLoc.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,
                          "127.0.0.1:9092,127.0.0.1:9093,127.0.0.1:9094");
        propertiesLoc.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG,
                          IntegerSerializer.class.getName());
        propertiesLoc.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,
                          StringSerializer.class.getName());
        propertiesLoc.put(ProducerConfig.LINGER_MS_CONFIG,
                          100);

        try (KafkaProducer<Integer, String> producerLoc = new KafkaProducer<>(propertiesLoc)) {
            for (int i = 0; i < 1_000_000; i++) {
                Future<RecordMetadata> sendLoc = producerLoc.send(new ProducerRecord<>("first-test",
                                                                                       "osman" + i));
            }
        }
        System.out.println("Producer finished");
    }
}
