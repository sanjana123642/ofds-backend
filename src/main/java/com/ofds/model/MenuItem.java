package com.ofds.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity @Table(name="menu_items")
public class MenuItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String description, category;
 @Column(nullable=false, precision=10, scale=2) private BigDecimal price;
 private boolean vegetarian=true, available=true;
 @ManyToOne(optional=false) private Restaurant restaurant;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public boolean isVegetarian(){return vegetarian;} public void setVegetarian(boolean v){vegetarian=v;}
 public boolean isAvailable(){return available;} public void setAvailable(boolean v){available=v;}
 public Restaurant getRestaurant(){return restaurant;} public void setRestaurant(Restaurant v){restaurant=v;}
}
