package swiggy.service;

import swiggy.dto.AddToCartDTO;
import swiggy.model.OrderTable;

import java.util.List;

public interface OrderService {
    void addToCart(AddToCartDTO dto);
    List<?>getCart(Long userId);
    void  removeItem(Long userId);
    void clearCart(Long userId);

    OrderTable placeOrder(Long userId);
    OrderTable UpdateOrderStatus(Long orderId,String orderStatus);
    OrderTable updatePaymentStatus(Long orderId,String paymentStatus);
    List<OrderTable>getOrders(Long userId);
}
