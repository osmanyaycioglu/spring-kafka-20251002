package org.training.mkk.springkafka.app.integration;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.header.Header;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.retrytopic.RetryTopicHeaders;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class KafkaIntegration {
    private final KafkaTemplate<Integer,String> kafkaTemplate;

    public void sendMessage(String message){
        CompletableFuture<SendResult<Integer, String>> sendLoc = kafkaTemplate.send("my-topic",
                                                                                    message);
        sendLoc.whenComplete((sr,ex) -> {
                if (ex != null){

                } else {
                    Iterable<Header> headersLoc = sr.getProducerRecord()
                                                    .headers()
                                                    .headers(RetryTopicHeaders.DEFAULT_HEADER_ATTEMPTS);
                    for (Header headerLoc : headersLoc) {
                        byte[] valueLoc = headerLoc.value();
                    }
                }
        });
    }


}
