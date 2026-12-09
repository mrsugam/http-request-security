package com.engineeringdigest.http_request_demo.consumer;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AnalysticsListener {

    @KafkaListener(topics = "user-events", groupId = "notification-service")
    public void handleUserEvent(ConsumerRecord<String, String> record){
        log.info("[ANALYSTICS] key={} offset={} value={}",
                record.key(), record.partition(), record.offset(), record.value());
        log.info("[ANALYSTICS] Recording signup metrics...");
    }
}
