package com.mycodewave.iprato.service;

import com.mycodewave.iprato.io.OrderRequest;
import com.mycodewave.iprato.io.OrderResponse;

public interface OrderService {

    //OrderResponse createOrderWithPayment(OrderRequest request);

    OrderResponse createOrderWithNoPayment(OrderRequest request);
}
