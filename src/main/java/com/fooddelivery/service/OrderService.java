package com.fooddelivery.service;
import com.fooddelivery.dto.CreateOrderRequest; import com.fooddelivery.model.*; import com.fooddelivery.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal; import java.util.List;
@Service public class OrderService {
 private final FoodOrderRepository orders; private final RestaurantService restaurantService; private final MenuItemRepository menuItems;
 public OrderService(FoodOrderRepository o,RestaurantService r,MenuItemRepository m){orders=o;restaurantService=r;menuItems=m;}
 @Transactional public FoodOrder placeOrder(CreateOrderRequest request){
  Restaurant restaurant=restaurantService.getRestaurant(request.restaurantId()); if(!restaurant.isActive())throw new IllegalStateException("Restaurant is not accepting orders");
  FoodOrder order=new FoodOrder(request.customerName(),request.deliveryAddress(),restaurant); BigDecimal total=BigDecimal.ZERO;
  for(CreateOrderRequest.OrderLine line:request.items()){
   MenuItem item=menuItems.findById(line.menuItemId()).orElseThrow(()->new ResourceNotFoundException("Menu item",line.menuItemId()));
   if(!item.getRestaurant().getId().equals(restaurant.getId()))throw new IllegalArgumentException("All items must belong to the selected restaurant");
   if(!item.isAvailable())throw new IllegalArgumentException(item.getName()+" is unavailable");
   order.addItem(new OrderItem(item.getName(),line.quantity(),item.getPrice())); total=total.add(item.getPrice().multiply(BigDecimal.valueOf(line.quantity())));
  }
  order.setTotalAmount(total); return orders.save(order);
 }
 public FoodOrder getOrder(Long id){return orders.findById(id).orElseThrow(()->new ResourceNotFoundException("Order",id));}
 public List<FoodOrder> getCustomerOrders(String name){return orders.findByCustomerNameIgnoreCaseOrderByCreatedAtDesc(name);}
 @Transactional public FoodOrder updateStatus(Long id,OrderStatus status){FoodOrder o=getOrder(id); if(o.getStatus()==OrderStatus.DELIVERED||o.getStatus()==OrderStatus.CANCELLED)throw new IllegalStateException("A completed order cannot be changed"); if(status==OrderStatus.PLACED)throw new IllegalArgumentException("Cannot move an order back to PLACED"); o.setStatus(status); return o;}
}