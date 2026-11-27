package com.ofds.model;
import jakarta.persistence.*;
@Entity
public class Address {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String label, line1, city, state, postalCode;
 @ManyToOne(optional=false) private AppUser user;
 public Long getId(){return id;} public String getLabel(){return label;} public void setLabel(String v){label=v;}
 public String getLine1(){return line1;} public void setLine1(String v){line1=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getState(){return state;} public void setState(String v){state=v;}
 public String getPostalCode(){return postalCode;} public void setPostalCode(String v){postalCode=v;}
 public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
}
