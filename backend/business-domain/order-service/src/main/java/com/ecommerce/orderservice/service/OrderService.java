package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.dto.OrderRequest;
import com.ecommerce.orderservice.dto.OrderResponse;
import com.ecommerce.orderservice.exception.CustomerNotFoundException;
import com.ecommerce.orderservice.exception.InsufficientStockException;
import com.ecommerce.orderservice.model.Order;
import com.ecommerce.orderservice.model.OrderLine;
import com.ecommerce.orderservice.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private void validateCustomer(Long customerId) {
        if(customerId == null || customerId == 0)
            throw new CustomerNotFoundException(customerId);
    }

    private void validateProductStock(Long productId, Integer quantity) {
        if(quantity > 5) // simulación
            throw new InsufficientStockException(productId, quantity);
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {

        validateCustomer(request.customerId());
        request.items().forEach(li -> validateProductStock(li.productId(), li.quantity()));

        Order order = Order.builder()
                .customerId(request.customerId())
                .orderDate(LocalDateTime.now())
                .totalAmount(BigDecimal.ZERO)
                .build();

        request.items().forEach(li -> {
            OrderLine line = OrderLine.builder()
                    .productId(li.productId())
                    .quantity(li.quantity())
                    .priceAtTimeOfOrder(li.priceAtTimeOfOrder())
                    .order(order)
                    .build();
            order.getLines().add(line);
        });

        order.setTotalAmount(order.getLines().stream()
                .map(l -> l.getPriceAtTimeOfOrder().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
        );

        Order saved = orderRepository.save(order);

        return new OrderResponse(
                saved.getOrderId(),
                saved.getCustomerId(),
                saved.getOrderDate(),
                saved.getTotalAmount(),
                saved.getLines().stream().map(
                        l -> new OrderResponse.LineItem(l.getProductId(), l.getQuantity(), l.getPriceAtTimeOfOrder())
                ).toList()
        );
    }
}
