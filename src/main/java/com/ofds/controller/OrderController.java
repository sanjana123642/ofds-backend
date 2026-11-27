package com.ofds.controller;
import com.ofds.dto.ApiDtos.*;
import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.*;
@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final OrderRepository orders; private final RestaurantRepository restaurants; private final MenuItemRepository menu;
 private final AddressRepository addresses; private final PaymentRepository payments; private final CurrentUser current; private final UserRepository users;
 public OrderController(OrderRepository o,RestaurantRepository r,MenuItemRepository m,AddressRepository a,PaymentRepository p,CurrentUser c,UserRepository u){orders=o;restaurants=r;menu=m;addresses=a;payments=p;current=c;users=u;}
 @PostMapping @Transactional public ResponseEntity<?> place(@Valid @RequestBody PlaceOrderRequest r){
  AppUser customer=current.get(); Restaurant restaurant=restaurants.findById(r.restaurantId()).orElseThrow();
  Address address=addresses.findById(r.addressId()).orElseThrow(); if(!address.getUser().getId().equals(customer.getId()))return ResponseEntity.status(403).body("Address does not belong to you");
  FoodOrder order=new FoodOrder();order.setCustomer(customer);order.setRestaurant(restaurant);order.setDeliveryAddress(address);
  BigDecimal subtotal=BigDecimal.ZERO;
  for(CartLine line:r.items()){
   MenuItem item=menu.findById(line.menuItemId()).orElseThrow();
   if(!item.isAvailable()||!item.getRestaurant().getId().equals(restaurant.getId()))return ResponseEntity.badRequest().body("Invalid or unavailable menu item");
   OrderItem oi=new OrderItem();oi.setOrder(order);oi.setMenuItem(item);oi.setQuantity(line.quantity());oi.setUnitPrice(item.getPrice());oi.setLineTotal(item.getPrice().multiply(BigDecimal.valueOf(line.quantity())));subtotal=subtotal.add(oi.getLineTotal());order.getItems().add(oi);
  }
  BigDecimal gst=subtotal.multiply(new BigDecimal("0.05"));BigDecimal fee=new BigDecimal("30.00");
  order.setSubtotal(subtotal);order.setGst(gst);order.setDeliveryFee(fee);order.setTotal(subtotal.add(gst).add(fee));
  orders.save(order);
  Payment payment=new Payment();payment.setOrder(order);payment.setAmount(order.getTotal());
  PaymentMethod method=PaymentMethod.valueOf(r.paymentMethod().toUpperCase());payment.setMethod(method);payment.setStatus(method==PaymentMethod.COD?PaymentStatus.PENDING:PaymentStatus.PENDING);
  payment.setTransactionReference(method==PaymentMethod.ONLINE?"DEMO-"+UUID.randomUUID():"COD");payments.save(payment);
  return ResponseEntity.status(201).body(Map.of("order",order,"payment",payment,"message",method==PaymentMethod.ONLINE?"Demo payment created; mark paid using payment endpoint":"Order placed with cash on delivery"));
 }
 @GetMapping("/my") public List<FoodOrder> mine(){return orders.findByCustomerIdOrderByCreatedAtDesc(current.get().getId());}
 @GetMapping("/{id}") public ResponseEntity<?> get(@PathVariable Long id){FoodOrder o=orders.findById(id).orElseThrow();if(!o.getCustomer().getId().equals(current.get().getId())&&!o.getRestaurant().getOwner().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Forbidden");return ResponseEntity.ok(o);}
 @PostMapping("/{id}/cancel") public ResponseEntity<?> cancel(@PathVariable Long id){
  FoodOrder o=orders.findById(id).orElseThrow();if(!o.getCustomer().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Forbidden");
  if(o.getStatus()!=OrderStatus.PLACED&&o.getStatus()!=OrderStatus.ACCEPTED)return ResponseEntity.badRequest().body("Order cannot be cancelled after preparation starts");
  o.setStatus(OrderStatus.CANCELLED);orders.save(o);payments.findByOrderId(id).ifPresent(p->{if(p.getStatus()==PaymentStatus.PAID)p.setStatus(PaymentStatus.REFUND_INITIATED);payments.save(p);});return ResponseEntity.ok(o);
 }
 @PutMapping("/{id}/status") public ResponseEntity<?> status(@PathVariable Long id,@RequestBody StatusRequest r){
  FoodOrder o=orders.findById(id).orElseThrow();if(!o.getRestaurant().getOwner().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Forbidden");
  OrderStatus next=OrderStatus.valueOf(r.status().toUpperCase()); if(!validTransition(o.getStatus(),next))return ResponseEntity.badRequest().body("Invalid order status transition");
  o.setStatus(next);return ResponseEntity.ok(orders.save(o));
 }
 private boolean validTransition(OrderStatus a,OrderStatus b){
  return switch(a){case PLACED->b==OrderStatus.ACCEPTED||b==OrderStatus.REJECTED||b==OrderStatus.CANCELLED;case ACCEPTED->b==OrderStatus.PREPARING||b==OrderStatus.CANCELLED;case PREPARING->b==OrderStatus.PICKED_UP;case PICKED_UP->b==OrderStatus.OUT_FOR_DELIVERY;case OUT_FOR_DELIVERY->b==OrderStatus.DELIVERED;default->false;};
 }
}
