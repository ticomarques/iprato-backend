package com.mycodewave.iprato.service;

import com.mycodewave.iprato.io.CartRequest;
import com.mycodewave.iprato.io.CartResponse;

public interface CartService {

    CartResponse addToCart(CartRequest request);

    CartResponse getCart();

    void clearCart();

    CartResponse removeFromCart(CartRequest cartRequest);
}
