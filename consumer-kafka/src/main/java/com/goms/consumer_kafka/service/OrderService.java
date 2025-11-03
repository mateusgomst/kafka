package com.goms.consumer_kafka.service;

import com.goms.consumer_kafka.dto.OrderDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    // @KafkaListener(topics = "napoleao-order-processed", containerFactory = "orderKafkaListenerContainerFactory")
    @KafkaListener(topicPartitions = @TopicPartition(topic = "order-processed", partitions = { "1" }), containerFactory = "orderKafkaListenerContainerFactory")
    public void orderListener(OrderDTO order) {
        System.out.println("Received Message Consumer 01: " + order.getProduct());
    }
}
