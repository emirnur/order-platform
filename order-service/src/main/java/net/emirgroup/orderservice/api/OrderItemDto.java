package net.emirgroup.orderservice.api;

import net.emirgroup.orderservice.domain.OrderItemEntity;

import java.math.BigDecimal;

/**
 * DTO for {@link OrderItemEntity}
 */
public record OrderItemDto(Long id, Long itemId, Integer quantity, BigDecimal priceAtPurchase) {
}