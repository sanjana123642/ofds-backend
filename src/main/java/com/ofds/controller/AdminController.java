package com.ofds.controller;
import com.ofds.model.*;
import com.ofds.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final UserRepository users;private final RestaurantRepository restaurants;private final OrderRepository orders;
 public AdminController(UserRepository u,RestaurantRepository r,OrderRepository o){users=u;restaurants=r;orders=o;}
 @GetMapping("/users") public List<AppUser> users(){return users.findAll();}
 @PutMapping("/users/{id}/active") public AppUser active(@PathVariable Long id,@RequestParam boolean value){AppUser u=users.findById(id).orElseThrow();u.setActive(value);return users.save(u);}
 @GetMapping("/restaurants") public List<Restaurant> restaurants(){return restaurants.findAll();}
 @PutMapping("/restaurants/{id}/approval") public Restaurant approve(@PathVariable Long id,@RequestParam boolean value){Restaurant r=restaurants.findById(id).orElseThrow();r.setApproved(value);return restaurants.save(r);}
 @GetMapping("/orders") public List<FoodOrder> orders(){return orders.findAll();}
 @GetMapping("/summary") public Map<String,Object> summary(){return Map.of("users",users.count(),"restaurants",restaurants.count(),"orders",orders.count());}
}
