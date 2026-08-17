package io.github.andreoliveirtw.orderservice;

import org.springframework.stereotype.Component;

import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger; 

import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
@Component
public class OrderMessageListener {
    private static final Logger log = LoggerFactory.getLogger(OrderMessageListener.class);
    private final OrderService service;

    @SqsListener("${app.sqs.orders-queue}")
    public void listen(CreateOrderRequest request) {
        Order order = service.createOrder(request);
        log.info("Order created from SQS message: id={}", order.getId());
    }
}
