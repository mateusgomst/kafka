package com.goms.producer_kafka.controller;

import com.goms.producer_kafka.dto.OrderDTO;
import com.goms.producer_kafka.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Void> createOrder(@RequestBody OrderDTO order){
        orderService.sendMessageOrder(order);
        return ResponseEntity.accepted().build();
    }
}