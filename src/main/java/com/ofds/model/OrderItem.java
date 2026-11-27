package com.ofds.model;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
@Entity @Table(name="order_items")
public class OrderItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @JsonIgnore @ManyToOne(optional=false) private FoodOrder order;
 @ManyToOne(optional=false) private MenuItem menuItem;
 private int quantity;
 @Column(precision=10,scale=2) private BigDecimal unitPrice, lineTotal;
 public Long getId(){return id;} public FoodOrder getOrder(){return order;} public void setOrder(FoodOrder v){order=v;}
 public MenuItem getMenuItem(){return menuItem;} public void setMenuItem(MenuItem v){menuItem=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
 public BigDecimal getLineTotal(){return lineTotal;} public void setLineTotal(BigDecimal v){lineTotal=v;}
}
