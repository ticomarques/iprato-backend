package com.mycodewave.iprato.controller;

import com.mycodewave.iprato.io.OrderRequest;
import com.mycodewave.iprato.io.OrderResponse;
import com.mycodewave.iprato.service.OrderService;
import com.razorpay.RazorpayException;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create")
    public OrderResponse createOrderWithNoPayment(@RequestBody OrderRequest request){
        return orderService.createOrderWithNoPayment(request);
    }
}
