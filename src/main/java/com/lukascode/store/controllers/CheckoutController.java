package com.lukascode.store.controllers;

import com.lukascode.store.dtos.CheckoutDto;
import com.lukascode.store.dtos.CheckoutResponse;
import com.lukascode.store.dtos.ErrorDto;
import com.lukascode.store.exceptions.CartEmptyException;
import com.lukascode.store.exceptions.CartNotFoundException;
import com.lukascode.store.services.CheckoutService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/checkout")
public class CheckoutController {

    private final CheckoutService checkoutService;

    @PostMapping
    public CheckoutResponse checkout(
            @Valid @RequestBody CheckoutDto checkoutDto) {
        return checkoutService.checkout(checkoutDto);
    }

    @ExceptionHandler({CartNotFoundException.class, CartEmptyException.class})
    public ResponseEntity<ErrorDto>handleException(Exception ex) {
        return ResponseEntity.badRequest().body(new ErrorDto(ex.getMessage()));
    }
}
