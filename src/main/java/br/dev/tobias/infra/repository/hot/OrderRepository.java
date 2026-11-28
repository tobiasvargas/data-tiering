package br.dev.tobias.infra.repository.hot;

import br.dev.tobias.domain.entity.hot.Order;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderRepository implements PanacheRepository<Order> {

}
