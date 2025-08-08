package com.example.postgres.demo.services.kafka.addMessage;

import com.example.postgres.demo.dto.MessageQueueRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AddMessageKafkaSender {
    private final KafkaTemplate<String, MessageQueueRequest> kafkaTemplate;

    @Value("${kafka.topics.add-message}")
    private String addMessageTopicName;

    public AddMessageKafkaSender(KafkaTemplate<String, MessageQueueRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(MessageQueueRequest message) {
        log.info("Sending : {}", message);
        log.info("--------------------------------");

        kafkaTemplate.send(addMessageTopicName, message);
    }
}

