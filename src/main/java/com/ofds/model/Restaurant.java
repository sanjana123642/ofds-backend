package com.ofds.model;
import jakarta.persistence.*;
@Entity
public class Restaurant {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String description, cuisine, address;
 private double rating;
 private boolean approved=true, active=true;
 @ManyToOne(optional=false) private AppUser owner;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getCuisine(){return cuisine;} public void setCuisine(String v){cuisine=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public double getRating(){return rating;} public void setRating(double v){rating=v;}
 public boolean isApproved(){return approved;} public void setApproved(boolean v){approved=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
 public AppUser getOwner(){return owner;} public void setOwner(AppUser v){owner=v;}
}
