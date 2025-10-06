package com.example.orders.listener;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import com.example.orders.domain.event.OrderCreateEvent;

import lombok.extern.slf4j.Slf4j;

import com.example.orders.domain.entity.Order;

@Slf4j
@Component
public class OrderEventListener {
    @Async
    @EventListener
    public void handleOrderCreated(OrderCreateEvent event) {
        var order = event.getOrder();
        log.info("📦 Nuevo pedido creado: Cliente={} | Total={}", order.getCustomerName(), order.getTotal());
    }

}
