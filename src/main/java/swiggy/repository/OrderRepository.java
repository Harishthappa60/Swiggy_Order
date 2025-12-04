package swiggy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import swiggy.model.OrderTable;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<OrderTable,Long> {
    List<OrderTable>findByUserId(Long userId);
}
