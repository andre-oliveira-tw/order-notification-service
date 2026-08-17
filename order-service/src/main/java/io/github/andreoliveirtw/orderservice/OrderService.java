package io.github.andreoliveirtw.orderservice;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import org.slf4j.Logger; 

import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
@Service
public class OrderService {
    private final OrderRepository repository;
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order();
        order.setCustomerId(request.customerId());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        Order saved = repository.save(order);
        log.info("Order created via REST: id={}", saved.getId());
        return saved;
    }

    public Optional<Order> findById(Long id) {
        return repository.findById(id);
    }
}
