package br.dev.tobias.domain.service;

import br.dev.tobias.domain.entity.cold.OrderCold;
import br.dev.tobias.domain.entity.hot.Order;
import br.dev.tobias.domain.enumerator.OrderStatus;
import br.dev.tobias.domain.exception.NotConfirmedColdBaseException;
import br.dev.tobias.domain.response.OrderResponse;
import br.dev.tobias.infra.repository.cold.OrderColdRepository;
import br.dev.tobias.infra.repository.hot.OrderRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class OrderService {
    @Inject
    OrderRepository repository;
    @Inject
    OrderColdRepository coldRepository;

    @Transactional
    public void closeOrder(Long orderId) {
        repository.findByIdOptional(orderId)
                .ifPresent(order -> {
                    order.closeOrder();
                    repository.persist(order);

                    moveDataToColdDatabase(order);
                    purgeData(orderId);
                });
    }

    private void moveDataToColdDatabase(Order order) {
        var orderCold = new OrderCold(order);
        coldRepository.persist(orderCold);
    }

    private void purgeData(Long orderId) {
        repository.deleteById(orderId);
    }

    public List<OrderResponse> findOrders(OrderStatus status, boolean confirmed) {
        boolean isColdData = OrderStatus.CLOSED.equals(status);
        if (isColdData && !confirmed) {
            throw new NotConfirmedColdBaseException();
        }
        if (isColdData) {
            return coldRepository.findAll().stream().map(OrderResponse::from).toList();
        }
        return repository.findAll().stream().map(OrderResponse::from).toList();

    }
}
