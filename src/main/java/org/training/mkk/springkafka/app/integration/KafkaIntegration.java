package org.training.mkk.springkafka.app.integration;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaIntegration {
    private final KafkaTemplate<Integer,String> kafkaTemplate;

    public void sendMessage(String message){
        kafkaTemplate.send("my-topic", message);
    }

}
