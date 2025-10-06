package com.example.orders.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.example.orders.domain.entity.Order;
import com.example.orders.repository.OrderRepository;
import com.example.orders.service.OrderService;
import org.springframework.ui.Model;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("orders", orderService.findAll());
        return "orders/list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("order", new Order());
        return "orders/new";
    }

    @PostMapping("/save")
    public String create(@ModelAttribute("order") Order order) {
        orderService.createOrder(order.getCustomerName(), order.getTotal());
        return "redirect:/orders";
    }
}
