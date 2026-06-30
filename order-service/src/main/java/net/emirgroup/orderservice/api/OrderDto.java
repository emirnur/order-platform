package net.emirgroup.orderservice.api;

import net.emirgroup.orderservice.domain.OrderEntity;
import net.emirgroup.orderservice.domain.OrderStatus;

import java.math.BigDecimal;
import java.util.Set;

/**
 * DTO for {@link OrderEntity}
 */
public record OrderDto(Long id, Long customerId, String address, BigDecimal totalAmount, String courierName,
                       Integer etaMinutes, OrderStatus orderStatus, Set<OrderItemDto> orderItemEntities) {
}