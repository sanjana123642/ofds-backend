package com.ofds.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@Entity @Table(name="orders")
public class FoodOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser customer;
 @ManyToOne(optional=false) private Restaurant restaurant;
 @ManyToOne private Address deliveryAddress;
 @Enumerated(EnumType.STRING) private OrderStatus status=OrderStatus.PLACED;
 @Column(precision=10,scale=2) private BigDecimal subtotal, gst, deliveryFee, total;
 private LocalDateTime createdAt=LocalDateTime.now();
 @OneToMany(mappedBy="order", cascade=CascadeType.ALL, orphanRemoval=true) private List<OrderItem> items=new ArrayList<>();
 @ManyToOne private AppUser deliveryPartner;
 public Long getId(){return id;} public AppUser getCustomer(){return customer;} public void setCustomer(AppUser v){customer=v;}
 public Restaurant getRestaurant(){return restaurant;} public void setRestaurant(Restaurant v){restaurant=v;}
 public Address getDeliveryAddress(){return deliveryAddress;} public void setDeliveryAddress(Address v){deliveryAddress=v;}
 public OrderStatus getStatus(){return status;} public void setStatus(OrderStatus v){status=v;}
 public BigDecimal getSubtotal(){return subtotal;} public void setSubtotal(BigDecimal v){subtotal=v;}
 public BigDecimal getGst(){return gst;} public void setGst(BigDecimal v){gst=v;}
 public BigDecimal getDeliveryFee(){return deliveryFee;} public void setDeliveryFee(BigDecimal v){deliveryFee=v;}
 public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;}
 public LocalDateTime getCreatedAt(){return createdAt;} public List<OrderItem> getItems(){return items;}
 public AppUser getDeliveryPartner(){return deliveryPartner;} public void setDeliveryPartner(AppUser v){deliveryPartner=v;}
}
