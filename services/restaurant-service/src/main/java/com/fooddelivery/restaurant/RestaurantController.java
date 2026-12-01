package com.fooddelivery.restaurant;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
    private final RestaurantRepository repository;
    public RestaurantController(RestaurantRepository repository) { this.repository = repository; }
    @GetMapping public List<Restaurant> findAll() { return repository.findAll(); }
    @GetMapping("/{id}") public Restaurant findById(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND, "Restaurant not found")); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Restaurant create(@Valid @RequestBody RestaurantRequest request) { return repository.save(new Restaurant(request.name(), request.address())); }
    public record RestaurantRequest(@NotBlank String name, String address) {}
}