package org.training.mkk.springkafka.app.input.kafka;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.lang.reflect.Type;

@Component
public class KafkaListenerMyBean {

    @KafkaListener(groupId = "my-topic-group-5", clientIdPrefix = "sg", topics = "my-topic", concurrency = "4")
    public void listen(String str) {
        System.out.println("Received : " + str + " Thread : " + Thread.currentThread()
                                                                                         .getName());
    }


//    @KafkaListener(groupId = "spring-group-4", clientIdPrefix = "sg2", topics = "first-test", concurrency = "4")
//    public void listen2(ConsumerRecord<Integer,String> cr) {
//        System.out.println("Received : " + cr + " Thread : " + Thread.currentThread()
//                                                                      .getName());
//
//    }


}
