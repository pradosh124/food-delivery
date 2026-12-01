package com.fooddelivery.controller;
import com.fooddelivery.model.*; import com.fooddelivery.service.RestaurantService; import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.math.BigDecimal; import java.util.List;
@RestController @RequestMapping("/api/restaurants") public class RestaurantController {
 private final RestaurantService service; public RestaurantController(RestaurantService s){service=s;}
 @GetMapping public List<Restaurant> getAll(){return service.getRestaurants();}
 @GetMapping("/{id}") public Restaurant getOne(@PathVariable Long id){return service.getRestaurant(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Restaurant create(@Valid @RequestBody RestaurantRequest r){return service.createRestaurant(r.name(),r.address());}
 @GetMapping("/{id}/menu") public List<MenuItem> getMenu(@PathVariable Long id){return service.getMenu(id);}
 @PostMapping("/{id}/menu") @ResponseStatus(HttpStatus.CREATED) public MenuItem addMenuItem(@PathVariable Long id,@Valid @RequestBody MenuItemRequest r){return service.addMenuItem(id,r.name(),r.description(),r.price());}
 public record RestaurantRequest(@NotBlank String name,@NotBlank String address){}
 public record MenuItemRequest(@NotBlank String name,String description,@NotNull @DecimalMin("0.01") BigDecimal price){}
}