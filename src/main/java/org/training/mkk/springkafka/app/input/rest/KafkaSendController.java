package org.training.mkk.springkafka.app.input.rest;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.training.mkk.springkafka.app.business.KafkaSendService;

@RestController
@RequestMapping("/api/v1/kafka/send")
@RequiredArgsConstructor
public class KafkaSendController {
    private final KafkaSendService kafkaSendService;

    @GetMapping("/one")
    public void sendOne(@RequestParam String message) {
        kafkaSendService.kafkaSend(message);
    }

    @GetMapping("/many")
    public void sendOne(@RequestParam Integer messageCount,
                        @RequestParam String message) {
        kafkaSendService.kafkaSendMany(message,messageCount);
    }

}
