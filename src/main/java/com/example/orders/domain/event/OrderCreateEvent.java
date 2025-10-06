package com.example.orders.domain.event;

import org.springframework.context.ApplicationEvent;
import com.example.orders.domain.entity.Order;

public class OrderCreateEvent extends ApplicationEvent {
    private final Order order;

    public OrderCreateEvent(Object source, Order order) {
        super(source);
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }

}
