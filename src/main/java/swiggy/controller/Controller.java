package swiggy.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import swiggy.dto.AddToCartDTO;
import swiggy.model.OrderTable;
import swiggy.service.OrderService;

import java.util.List;

@RestController
public class Controller {
    private final OrderService service;

    public Controller(OrderService service) {
        this.service = service;
    }

    @PostMapping("/cart/add")
    public ResponseEntity<String>addToCart(@RequestBody AddToCartDTO dto){
        service.addToCart(dto);
        return ResponseEntity.ok("Item  added to cart");
    }
    @GetMapping("/cart/view")
    public ResponseEntity<?>viewCart(@RequestParam Long userId){
        return ResponseEntity.ok(service.getCart(userId));
    }
    @DeleteMapping("/cart/delete")
    private ResponseEntity<String>remove(@RequestParam Long id){
        service.removeItem(id);
        return ResponseEntity.ok("Item removed");
    }
    @DeleteMapping("/cart/clear")
    public ResponseEntity<String>clearCart(@RequestParam Long userId){
        service.clearCart(userId);
        return ResponseEntity.ok("Cart cleared");
    }
    @PostMapping("/place")
    public ResponseEntity<OrderTable>placeOrder(@RequestParam Long userId){
        return ResponseEntity.ok(service.placeOrder(userId));
    }
    @PatchMapping("/payment")
    public ResponseEntity<OrderTable>payment(@RequestParam Long orderId,@RequestParam String status){
        return ResponseEntity.ok(service.updatePaymentStatus(orderId,status));
    }
    @PatchMapping("/status")
    public ResponseEntity<OrderTable>status(@RequestParam Long orderId,@RequestParam String status){
        return ResponseEntity.ok(service.UpdateOrderStatus(orderId, status));
    }
    @GetMapping("/orders")
    public ResponseEntity<List<OrderTable>>orders(@RequestParam Long userId){
        return ResponseEntity.ok(service.getOrders(userId));
    }

}
