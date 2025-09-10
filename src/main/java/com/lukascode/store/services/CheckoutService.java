package com.lukascode.store.services;

import com.lukascode.store.dtos.CheckoutDto;
import com.lukascode.store.dtos.CheckoutResponse;
import com.lukascode.store.dtos.ErrorDto;
import com.lukascode.store.entities.Order;
import com.lukascode.store.exceptions.CartEmptyException;
import com.lukascode.store.exceptions.CartNotFoundException;
import com.lukascode.store.repositories.CartRepository;
import com.lukascode.store.repositories.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CheckoutService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final AuthService authService;
    private final CartService cartService;

    public CheckoutResponse checkout(CheckoutDto checkoutDto) {

        var cart = cartRepository.getCartWithItems(checkoutDto.getCartId()).orElse(null);
        if (cart == null) {
            throw  new CartNotFoundException();
        }
        if (cart.isEmpty()) {
            System.out.println("dupa");
            throw new CartEmptyException();
        }
        var order = Order.fromCart(cart, authService.getCurrentUser());

        orderRepository.save(order);
        cartService.clearCart(cart.getId());
        return new CheckoutResponse(order.getId());

    }
}
