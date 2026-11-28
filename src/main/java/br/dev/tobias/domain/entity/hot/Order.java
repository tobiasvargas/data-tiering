package br.dev.tobias.domain.entity.hot;

import br.dev.tobias.domain.enumerator.OrderStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.DynamicUpdate;

import java.math.BigDecimal;

@Entity
@Table(schema = "hot", name = "orders")
@DynamicUpdate
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productTitle;
    private Integer productQuantity;
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus;

    public Order() {
    }


    public void closeOrder() {
        this.orderStatus = OrderStatus.CLOSED;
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
