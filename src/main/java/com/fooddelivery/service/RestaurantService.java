package com.fooddelivery.service;
import com.fooddelivery.model.*; import com.fooddelivery.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.util.List;
@Service public class RestaurantService {
 private final RestaurantRepository restaurants; private final MenuItemRepository menuItems;
 public RestaurantService(RestaurantRepository r,MenuItemRepository m){restaurants=r;menuItems=m;}
 public List<Restaurant> getRestaurants(){return restaurants.findAll();}
 public Restaurant getRestaurant(Long id){return restaurants.findById(id).orElseThrow(()->new ResourceNotFoundException("Restaurant",id));}
 @Transactional public Restaurant createRestaurant(String name,String address){return restaurants.save(new Restaurant(name,address));}
 public List<MenuItem> getMenu(Long id){getRestaurant(id);return menuItems.findByRestaurantIdAndAvailableTrue(id);}
 @Transactional public MenuItem addMenuItem(Long id,String name,String description,BigDecimal price){return menuItems.save(new MenuItem(name,description,price,getRestaurant(id)));}
}