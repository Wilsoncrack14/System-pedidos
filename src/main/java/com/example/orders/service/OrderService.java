package com.example.orders.service;

import java.util.List;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.example.orders.domain.entity.Order;
import com.example.orders.repository.OrderRepository;
import com.example.orders.domain.event.OrderCreateEvent;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher publisher;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order createOrder(String customerName, Double total) {
        Order order = new Order(customerName, total);
        Order saved = orderRepository.save(order);

        // Publicar el evento
        publisher.publishEvent(new OrderCreateEvent(this, saved));

        return saved;
    }

}
