package br.dev.tobias.infra.repository.cold;

import br.dev.tobias.domain.entity.cold.OrderCold;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OrderColdRepository implements PanacheRepository<OrderCold> {
}
