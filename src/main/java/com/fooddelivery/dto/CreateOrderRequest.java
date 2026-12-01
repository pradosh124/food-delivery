package com.fooddelivery.dto;
import jakarta.validation.constraints.*; import java.util.List;
public record CreateOrderRequest(@NotBlank String customerName,@NotBlank String deliveryAddress,@NotNull @Positive Long restaurantId,@NotEmpty List<@NotNull OrderLine> items){ public record OrderLine(@NotNull @Positive Long menuItemId,@NotNull @Min(1) @Max(50) Integer quantity){} }