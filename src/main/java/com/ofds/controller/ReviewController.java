package com.ofds.controller;
import com.ofds.dto.ApiDtos.ReviewRequest;
import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/reviews")
public class ReviewController {
 private final ReviewRepository reviews;private final OrderRepository orders;private final CurrentUser current;
 public ReviewController(ReviewRepository r,OrderRepository o,CurrentUser c){reviews=r;orders=o;current=c;}
 @PostMapping("/{orderId}") public ResponseEntity<?> add(@PathVariable Long orderId,@Valid @RequestBody ReviewRequest r){
  FoodOrder o=orders.findById(orderId).orElseThrow();if(!o.getCustomer().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Forbidden");
  if(o.getStatus()!=OrderStatus.DELIVERED)return ResponseEntity.badRequest().body("Only delivered orders can be reviewed");
  if(reviews.existsByOrderId(orderId))return ResponseEntity.badRequest().body("Order already reviewed");
  Review v=new Review();v.setOrder(o);v.setCustomer(current.get());v.setRating(r.rating());v.setComment(r.comment());return ResponseEntity.status(201).body(reviews.save(v));
 }
 @GetMapping("/restaurant/{restaurantId}") public List<Review> restaurant(@PathVariable Long restaurantId){return reviews.findByOrderRestaurantId(restaurantId);}
}
