package com.goms.consumer_kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

import com.goms.consumer_kafka.dto.OrderDTO;
import com.goms.consumer_kafka.entity.Product;
import com.goms.consumer_kafka.repository.ProductRepository;

@Service
public class OrderService {

    private ProductRepository productRepository;

    public OrderService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // @KafkaListener(topics = "napoleao-order-processed", containerFactory = "orderKafkaListenerContainerFactory")
    @KafkaListener(topicPartitions = @TopicPartition(topic = "order-processed", partitions = { "1" }), containerFactory = "orderKafkaListenerContainerFactory")
    public void orderListener(OrderDTO order) {
        System.out.println("Received Message Consumer 01: " + order.getProductToString());

        Product product = new Product();
        product.setPrice(order.getPrice());
        product.setProduct(order.getProduct());
        System.out.println("Saving product to database: " + product.toString());
        productRepository.save(product);
    }
}
