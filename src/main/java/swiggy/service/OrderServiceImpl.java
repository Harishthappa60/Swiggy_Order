package swiggy.service;

import lombok.RequiredArgsConstructor;
import swiggy.dto.AddToCartDTO;
import swiggy.enums.OrderStatus;
import swiggy.model.CartItem;
import swiggy.model.OrderTable;
import swiggy.repository.CartRepository;
import swiggy.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.List;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final CartRepository cartRepo;
    private final OrderRepository orderRepo;

    @Override
    public void addToCart(AddToCartDTO dto) {
        CartItem cartItem = CartItem.builder()
                .userId(dto.getUserId())
                .foodId(dto.getFoodId())
                .price(dto.getPrice())
                .quantity(dto.getQuantity())
                .build();
        cartRepo.save(cartItem);

    }

    @Override
    public List<CartItem> getCart(Long userId) {
        return cartRepo.findByUserId(userId);
    }

    @Override
    public void removeItem(Long userId) {
        cartRepo.deleteById(userId);
    }

    @Override
    public void clearCart(Long userId) {
        cartRepo.deleteByUserId(userId);
    }

    @Override
    public OrderTable placeOrder(Long userId) {
        List<CartItem> cart = cartRepo.findByUserId(userId);
        if (cart.isEmpty()) throw new RuntimeException("Cart is empty");
        double total = cart.stream()
                .mapToDouble(c -> c.getPrice() * c.getQuantity())
                .sum();
        OrderTable order = OrderTable.builder()
                .userId(userId)
                .items(cart)
                .totalAmount(total)
                .paymentStatus("Pending")
                .status(OrderStatus.ORDER_PLACED)
                .createdAt(LocalDateTime.now())
                .build();
        OrderTable saved = orderRepo.save(order);
        return saved;
    }

    @Override
    public OrderTable UpdateOrderStatus(Long orderId, String orderStatus) {
        OrderTable order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.valueOf(orderStatus));
        return orderRepo.save(order);
    }

    @Override
    public OrderTable updatePaymentStatus(Long orderId, String paymentStatus) {
        OrderTable order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        order.setPaymentStatus(paymentStatus);
        return orderRepo.save(order);
    }

    @Override
    public List<OrderTable> getOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }
}
