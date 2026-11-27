package com.ofds.dto;
import jakarta.validation.constraints.*;
import java.util.List;
public class ApiDtos {
 public record RegisterRequest(@NotBlank String name,@Email @NotBlank String email,@NotBlank @Size(min=8) String password,String phone, String role) {}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password) {}
 public record AuthResponse(String token, Long userId, String name, String email, String role) {}
 public record RestaurantRequest(@NotBlank String name,String description,String cuisine,String address) {}
 public record MenuRequest(@NotBlank String name,String description,String category,@NotNull @Positive java.math.BigDecimal price,boolean vegetarian) {}
 public record AddressRequest(String label,@NotBlank String line1,@NotBlank String city,String state,String postalCode) {}
 public record CartLine(Long menuItemId,@Min(1) int quantity) {}
 public record PlaceOrderRequest(@NotNull Long restaurantId,@NotNull Long addressId,@NotEmpty List<CartLine> items,String paymentMethod) {}
 public record StatusRequest(String status) {}
 public record AssignRequest(Long deliveryPartnerId) {}
 public record ReviewRequest(@Min(1) @Max(5) int rating,String comment) {}
}
