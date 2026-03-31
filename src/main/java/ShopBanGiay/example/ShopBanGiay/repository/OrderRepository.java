package ShopBanGiay.example.ShopBanGiay.repository;

import ShopBanGiay.example.ShopBanGiay.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
