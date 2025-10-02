package org.training.mkk.springkafka.app.business;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.stereotype.Service;
import org.training.mkk.springkafka.app.integration.KafkaIntegration;

@Service
@RequiredArgsConstructor
public class KafkaSendService {
    private final KafkaIntegration kafkaIntegration;

    public void kafkaSend(String message) {
        kafkaIntegration.sendMessage(message);
    }

    public void kafkaSendMany(final String messageParam,
                              Integer messageCount) {
        for (int m = 0; m < messageCount; m++) {
            kafkaIntegration.sendMessage(messageParam + "-" + m);
        }
    }
}
