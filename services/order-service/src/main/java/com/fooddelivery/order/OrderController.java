package com.fooddelivery.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController @RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repository;
    public OrderController(OrderRepository repository){this.repository=repository;}
    @GetMapping("/{id}") public CustomerOrder get(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
    @GetMapping public List<CustomerOrder> byCustomer(@RequestParam String customerName){return repository.findByCustomerNameIgnoreCase(customerName);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder create(@Valid @RequestBody CreateOrderRequest request){return repository.save(new CustomerOrder(request.customerName(),request.deliveryAddress(),request.restaurantId(),request.totalAmount()));}
    @PatchMapping("/{id}/status") public CustomerOrder updateStatus(@PathVariable Long id,@RequestBody StatusRequest request){CustomerOrder order=get(id);order.setStatus(request.status());return repository.save(order);}
    public record CreateOrderRequest(@NotBlank String customerName,@NotBlank String deliveryAddress,@NotNull Long restaurantId,@NotNull @DecimalMin("0.01") BigDecimal totalAmount){}
    public record StatusRequest(@NotBlank String status){}
}