package swiggy.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import swiggy.model.CartItem;

import java.util.List;

@org.springframework.stereotype.Repository
public interface CartRepository extends JpaRepository<CartItem,Long> {
    List<CartItem>findByUserId(Long userId);
    void deleteByUserId(Long userId);

}
