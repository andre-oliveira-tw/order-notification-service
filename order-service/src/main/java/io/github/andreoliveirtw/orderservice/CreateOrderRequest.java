package io.github.andreoliveirtw.orderservice;

import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(@NotBlank String customerId) {}