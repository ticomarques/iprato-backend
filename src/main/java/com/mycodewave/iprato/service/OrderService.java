package com.mycodewave.iprato.service;

import com.mycodewave.iprato.io.OrderRequest;
import com.mycodewave.iprato.io.OrderResponse;

import java.util.List;
import java.util.Map;

public interface OrderService {

    //OrderResponse createOrderWithPayment(OrderRequest request);

    OrderResponse createOrderWithNoPayment(OrderRequest request);

    void verifyPayment(Map<String, String> paymentData, String status);

    List<OrderResponse> getUserOrders();

    void removeOrder(String orderId);

    List<OrderResponse> getOrdersOfAllUsers();

    void updateOrderStatus(String orderId, String status);
}
