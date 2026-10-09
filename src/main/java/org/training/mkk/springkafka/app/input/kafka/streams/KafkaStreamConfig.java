package org.training.mkk.springkafka.app.input.kafka.streams;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.StreamsConfig;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.slf4j.event.KeyValuePair;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaStreamsDefaultConfiguration;
import org.springframework.kafka.config.KafkaStreamsConfiguration;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class KafkaStreamConfig {

    @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
    public KafkaStreamsConfiguration kafkaStreamsConfiguration() {
        Map<String, Object> propertiesLoc = new HashMap<>();
        propertiesLoc.put(StreamsConfig.APPLICATION_ID_CONFIG,
                          "app-1");
        propertiesLoc.put(StreamsConfig.BOOTSTRAP_SERVERS_CONFIG,
                          "127.0.0.1:9092,127.0.0.1:9093");
        propertiesLoc.put(StreamsConfig.DEFAULT_KEY_SERDE_CLASS_CONFIG,
                          Serdes.Integer()
                                .getClass());
        propertiesLoc.put(StreamsConfig.DEFAULT_VALUE_SERDE_CLASS_CONFIG,
                          Serdes.String()
                                .getClass());
        propertiesLoc.put(StreamsConfig.CLIENT_ID_CONFIG,
                          "client3");
        propertiesLoc.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                          "earliest");
        return new KafkaStreamsConfiguration(propertiesLoc);
    }

    @Bean
    public KStream<Integer, String> createKStream(StreamsBuilder streamsBuilderParam) {
        KStream<Integer, String> streamLoc = streamsBuilderParam.stream("perf-topic-1-1");

        streamLoc.peek(((k, v) -> System.out.println("key : " + k + " value : " + v)))
                 .mapValues(v -> v + " değiştirdim")
                 .to("to-test-topic",
                     Produced.with(Serdes.Integer(),
                                   Serdes.String()));

        streamLoc.peek((i, s) -> System.out.println("key : " + i + " value : " + s))
                 .mapValues(v -> v + " another")

                 .to("to-test-topic-2",
                     Produced.with(Serdes.Integer(),
                                   Serdes.String()));
        return streamLoc;
    }


}
