package swiggy.dto;

import lombok.Builder;

@Builder
public class AddToCartDTO {
    private Long UserId;
    private Long foodId;
    private Integer quantity;
    private Double price;

    public AddToCartDTO() {
    }

    public AddToCartDTO(Long userId, Long foodId, Integer quantity, Double price) {
        UserId = userId;
        this.foodId = foodId;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getUserId() {
        return UserId;
    }

    public void setUserId(Long userId) {
        UserId = userId;
    }

    public Long getFoodId() {
        return foodId;
    }

    public void setFoodId(Long foodId) {
        this.foodId = foodId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
