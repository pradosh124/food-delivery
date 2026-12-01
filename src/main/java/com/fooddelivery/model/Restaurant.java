package com.fooddelivery.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity @Table(name="restaurants")
public class Restaurant {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name; @NotBlank private String address; private boolean active=true;
 protected Restaurant() {}
 public Restaurant(String name,String address){this.name=name;this.address=address;}
 public Long getId(){return id;} public String getName(){return name;} public String getAddress(){return address;} public boolean isActive(){return active;}
 public void setName(String v){name=v;} public void setAddress(String v){address=v;} public void setActive(boolean v){active=v;}
}