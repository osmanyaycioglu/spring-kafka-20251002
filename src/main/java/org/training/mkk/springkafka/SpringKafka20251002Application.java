package org.training.mkk.springkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.EnableKafkaStreams;

@SpringBootApplication
@EnableKafka
@EnableKafkaStreams
public class SpringKafka20251002Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringKafka20251002Application.class,
                              args);

    }

}
