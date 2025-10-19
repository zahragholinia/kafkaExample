package ir.kafka.controller;

import ir.kafka.service.KafkaProducer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/kafka")
public class KafkaExampleController {
    private final KafkaProducer kafkaProducer;

    public KafkaExampleController(KafkaProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }

    @GetMapping()
    public void sendToTopic() {
        kafkaProducer.sendToTopicA("AAAAAAAAAAAAAAAAAAAAAAAAAAA");
        kafkaProducer.sendToTopicB("BBBBBBBBBBBBBBBBBBBBBBBBBBB");
    }
}
