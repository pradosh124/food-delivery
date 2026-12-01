package com.fooddelivery.model;
import jakarta.persistence.*; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*;
@Entity @Table(name="food_orders")
public class FoodOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String customerName; @Column(nullable=false) private String deliveryAddress;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private OrderStatus status;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal totalAmount;
 @Column(nullable=false) private LocalDateTime createdAt;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) private Restaurant restaurant;
 @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 protected FoodOrder() {}
 public FoodOrder(String n,String a,Restaurant r){customerName=n;deliveryAddress=a;restaurant=r;status=OrderStatus.PLACED;createdAt=LocalDateTime.now();totalAmount=BigDecimal.ZERO;}
 public void addItem(OrderItem i){items.add(i);i.setOrder(this);} public void setTotalAmount(BigDecimal v){totalAmount=v;} public void setStatus(OrderStatus v){status=v;}
 public Long getId(){return id;} public String getCustomerName(){return customerName;} public String getDeliveryAddress(){return deliveryAddress;} public OrderStatus getStatus(){return status;} public BigDecimal getTotalAmount(){return totalAmount;} public LocalDateTime getCreatedAt(){return createdAt;} public Restaurant getRestaurant(){return restaurant;} public List<OrderItem> getItems(){return items;}
}