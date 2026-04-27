package demo.ss15_2.repository;

import demo.ss15_2.model.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {
    @Modifying
    @Transactional
    @Query("update Order o set o.status = 'CANCELLED' where o.id = :orderId")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}
