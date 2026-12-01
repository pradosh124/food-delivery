package com.fooddelivery.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal;
@Entity @Table(name="menu_items")
public class MenuItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; private String description;
 @NotNull @DecimalMin("0.01") @Column(nullable=false,precision=10,scale=2) private BigDecimal price;
 private boolean available=true;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="restaurant_id") private Restaurant restaurant;
 protected MenuItem() {}
 public MenuItem(String n,String d,BigDecimal p,Restaurant r){name=n;description=d;price=p;restaurant=r;}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;} public BigDecimal getPrice(){return price;} public boolean isAvailable(){return available;} public Restaurant getRestaurant(){return restaurant;}
 public void setName(String v){name=v;} public void setDescription(String v){description=v;} public void setPrice(BigDecimal v){price=v;} public void setAvailable(boolean v){available=v;}
}