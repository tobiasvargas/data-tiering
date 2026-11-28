package br.dev.tobias.domain.response;

import br.dev.tobias.domain.entity.cold.OrderCold;
import br.dev.tobias.domain.entity.hot.Order;
import br.dev.tobias.domain.enumerator.OrderStatus;

import java.math.BigDecimal;

public record OrderResponse(
        Long id,
        String productTitle,
        Integer productQuantity,
        BigDecimal amount,
        OrderStatus orderStatus
) {

    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProductTitle(),
                order.getProductQuantity(),
                order.getAmount(),
                order.getOrderStatus());
    }

    public static OrderResponse from(OrderCold order) {
        return new OrderResponse(
                order.getId(),
                order.getProductTitle(),
                order.getProductQuantity(),
                order.getAmount(),
                order.getOrderStatus());
    }
}
