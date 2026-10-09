package org.training.mkk.springkafka.configs;

import org.apache.kafka.clients.admin.TopicDescription;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.common.TopicPartition;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class MyStarter implements ApplicationRunner {

    @Autowired
    private KafkaAdmin kafkaAdmin;

    @Autowired
    private DefaultKafkaConsumerFactory defaultKafkaConsumerFactory;

    @Override
    public void run(final ApplicationArguments args) throws Exception {
        Map<String, TopicDescription> stringTopicDescriptionMapLoc = kafkaAdmin.describeTopics("my-topic");
        TopicDescription              topicDescriptionLoc          = stringTopicDescriptionMapLoc.get("my-topic");
        System.out.println("" + topicDescriptionLoc);

//        Consumer consumerLoc = defaultKafkaConsumerFactory.createConsumer("my-group","client");
//        consumerLoc.assign(List.of("my-topic"));
//        TopicPartition topicPartitionLoc = new TopicPartition("my-topic", 1);
//
//        long positionLoc = consumerLoc.position(topicPartitionLoc);
//        long currentOffset = 1000;
//        if (positionLoc > 1000){
//            currentOffset = positionLoc - 1000;
//        } else {
//            currentOffset = 0;
//        }
//
//        consumerLoc.seek(topicPartitionLoc, currentOffset);
//        consumerLoc.close();

    }
}
