package com.bradesco.order_service;

import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(@NotBlank String customerId) {}