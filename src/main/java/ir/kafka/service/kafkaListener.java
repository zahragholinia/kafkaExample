package ir.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class kafkaListener {
    @KafkaListener(topics = "topicA", groupId = "gro")
    public void listenTopicA(String message) {
        System.out.println("This is topicA: " + message);
    }

    @KafkaListener(topics = "topicB", groupId = "gro")
    public void listenTopicB(String message) {
        System.out.println("This is topicB: " + message);
    }

    @KafkaListener(topics = {"topicA", "topicB"}, groupId = "groups")
    public void listenTopics(String message) {
        System.out.println("This is topics: " + message);
    }
}
