package ir.kafka.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendToTopicA(String message) {
        kafkaTemplate.send("topicA", message);
    }

    public void sendToTopicB(String message) {
        kafkaTemplate.send("topicB", message);
    }
}
