package com.fooddelivery.model;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String itemName; @Column(nullable=false) private Integer quantity;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal unitPrice;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="order_id") private FoodOrder order;
 protected OrderItem() {} public OrderItem(String n,Integer q,BigDecimal p){itemName=n;quantity=q;unitPrice=p;}
 public void setOrder(FoodOrder o){order=o;} public String getItemName(){return itemName;} public Integer getQuantity(){return quantity;} public BigDecimal getUnitPrice(){return unitPrice;}
}