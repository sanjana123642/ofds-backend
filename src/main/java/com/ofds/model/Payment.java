package com.ofds.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) private FoodOrder order;
 @Enumerated(EnumType.STRING) private PaymentMethod method;
 @Enumerated(EnumType.STRING) private PaymentStatus status;
 @Column(precision=10,scale=2) private BigDecimal amount;
 private String transactionReference;
 private LocalDateTime createdAt=LocalDateTime.now();
 public Long getId(){return id;} public FoodOrder getOrder(){return order;} public void setOrder(FoodOrder v){order=v;}
 public PaymentMethod getMethod(){return method;} public void setMethod(PaymentMethod v){method=v;}
 public PaymentStatus getStatus(){return status;} public void setStatus(PaymentStatus v){status=v;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
 public String getTransactionReference(){return transactionReference;} public void setTransactionReference(String v){transactionReference=v;}
}
