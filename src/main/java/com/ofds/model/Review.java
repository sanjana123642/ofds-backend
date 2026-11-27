package com.ofds.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Review {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private FoodOrder order;
 @ManyToOne(optional=false) private AppUser customer;
 private int rating;
 @Column(length=1000) private String comment;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public FoodOrder getOrder(){return order;} public void setOrder(FoodOrder v){order=v;}
 public AppUser getCustomer(){return customer;} public void setCustomer(AppUser v){customer=v;}
 public int getRating(){return rating;} public void setRating(int v){rating=v;}
 public String getComment(){return comment;} public void setComment(String v){comment=v;}
}
