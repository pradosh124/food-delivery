package com.fooddelivery.controller;
import com.fooddelivery.dto.CreateOrderRequest; import com.fooddelivery.model.*; import com.fooddelivery.service.OrderService; import jakarta.validation.Valid; import jakarta.validation.constraints.NotNull; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/orders") public class OrderController {
 private final OrderService service; public OrderController(OrderService s){service=s;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public FoodOrder placeOrder(@Valid @RequestBody CreateOrderRequest r){return service.placeOrder(r);}
 @GetMapping("/{id}") public FoodOrder getOrder(@PathVariable Long id){return service.getOrder(id);}
 @GetMapping public List<FoodOrder> getCustomerOrders(@RequestParam String customerName){return service.getCustomerOrders(customerName);}
 @PatchMapping("/{id}/status") public FoodOrder updateStatus(@PathVariable Long id,@Valid @RequestBody StatusRequest r){return service.updateStatus(id,r.status());}
 public record StatusRequest(@NotNull OrderStatus status){}
}