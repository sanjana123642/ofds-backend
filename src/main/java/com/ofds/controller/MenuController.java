package com.ofds.controller;
import com.ofds.dto.ApiDtos.MenuRequest;
import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class MenuController {
 private final MenuItemRepository menu; private final RestaurantRepository restaurants; private final CurrentUser current;
 public MenuController(MenuItemRepository m,RestaurantRepository r,CurrentUser c){menu=m;restaurants=r;current=c;}
 @GetMapping("/restaurants/{id}/menu") public List<MenuItem> menu(@PathVariable Long id){return menu.findByRestaurantIdAndAvailableTrue(id);}
 @GetMapping("/menu/search") public List<MenuItem> search(@RequestParam String q){return menu.findByNameContainingIgnoreCaseAndAvailableTrue(q);}
 @PostMapping("/restaurant/restaurants/{id}/menu") public ResponseEntity<?> add(@PathVariable Long id,@Valid @RequestBody MenuRequest r){
  Restaurant restaurant=restaurants.findById(id).orElseThrow(); if(!restaurant.getOwner().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Not your restaurant");
  MenuItem m=new MenuItem();m.setName(r.name());m.setDescription(r.description());m.setCategory(r.category());m.setPrice(r.price());m.setVegetarian(r.vegetarian());m.setRestaurant(restaurant);return ResponseEntity.status(201).body(menu.save(m));
 }
 @PutMapping("/restaurant/menu/{id}/availability") public ResponseEntity<?> availability(@PathVariable Long id,@RequestParam boolean available){
  MenuItem m=menu.findById(id).orElseThrow(); if(!m.getRestaurant().getOwner().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Not your item");
  m.setAvailable(available);return ResponseEntity.ok(menu.save(m));
 }
}
