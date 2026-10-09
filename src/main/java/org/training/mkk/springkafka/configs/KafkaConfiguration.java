package org.training.mkk.springkafka.configs;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

@Configuration
public class KafkaConfiguration {

    private KafkaAdmin kafkaAdmin;

    @Bean
    public NewTopic myTopic() {
        return TopicBuilder.name("my-topic")
                           .partitions(30)
                           .replicas(2)
                           .build();
    }

//    @Bean
//    public KafkaProperties kafkaProperties(KafkaProperties kafkaPropertiesParam){
//
//    }

}
