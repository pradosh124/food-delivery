package com.fooddelivery.order;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "customer_orders")
public class CustomerOrder {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false) private String customerName;
    @Column(nullable = false) private String deliveryAddress;
    @Column(nullable = false) private Long restaurantId;
    @Column(nullable = false) private BigDecimal totalAmount;
    @Column(nullable = false) private String status;
    @Column(nullable = false) private LocalDateTime createdAt;
    protected CustomerOrder() {}
    public CustomerOrder(String customerName, String deliveryAddress, Long restaurantId, BigDecimal totalAmount) { this.customerName=customerName; this.deliveryAddress=deliveryAddress; this.restaurantId=restaurantId; this.totalAmount=totalAmount; this.status="PLACED"; this.createdAt=LocalDateTime.now(); }
    public Long getId(){return id;} public String getCustomerName(){return customerName;} public String getDeliveryAddress(){return deliveryAddress;} public Long getRestaurantId(){return restaurantId;} public BigDecimal getTotalAmount(){return totalAmount;} public String getStatus(){return status;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void setStatus(String status){this.status=status;}
}