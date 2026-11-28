package br.dev.tobias.domain.entity.cold;

import br.dev.tobias.domain.entity.hot.Order;
import br.dev.tobias.domain.enumerator.OrderStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Entity
@Table(schema = "cold", name = "orders")
@Immutable
public class OrderCold {

    @Id
    private Long id;
    private String productTitle;
    private Integer productQuantity;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    public OrderCold() {
    }

    public OrderCold(Order order) {
        this.id = order.getId();
        this.productTitle = order.getProductTitle();
        this.productQuantity = order.getProductQuantity();
        this.amount = order.getAmount();
        this.orderStatus = order.getOrderStatus();
    }

    public Long getId() {
        return id;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public Integer getProductQuantity() {
        return productQuantity;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }
}
