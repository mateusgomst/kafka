package com.goms.producer_kafka.service;

import com.goms.producer_kafka.dto.OrderDTO;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderService {

    private final KafkaTemplate<String, OrderDTO> kafkaTemplateOrder;
    private final Random random = new Random();

    public OrderService(KafkaTemplate<String, OrderDTO> kafkaTemplateOrder) {
        this.kafkaTemplateOrder = kafkaTemplateOrder;
    }

    @SuppressWarnings("null")
    public void sendMessageOrder(OrderDTO order) {
        int partition = random.nextInt(2);
        System.out.println("Sending order to partition " + partition);
        System.out.println("Sending Order:" + order.getProduct());
        kafkaTemplateOrder.send("order-processed", partition, null, order);
    }
}
