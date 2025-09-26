package imomjon.uz.app.modules.repo;

import imomjon.uz.app.modules.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
  Order findByDiningTableIdAndPaid(Long diningTableId, Boolean paid);
}