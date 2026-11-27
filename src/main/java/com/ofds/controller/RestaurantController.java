package com.ofds.controller;
import com.ofds.dto.ApiDtos.RestaurantRequest;
import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api")
public class RestaurantController {
 private final RestaurantRepository restaurants; private final CurrentUser current; private final UserRepository users;
 public RestaurantController(RestaurantRepository r,CurrentUser c,UserRepository u){restaurants=r;current=c;users=u;}
 @GetMapping("/restaurants") public List<Restaurant> all(){return restaurants.findByActiveTrueAndApprovedTrue();}
 @GetMapping("/restaurants/search") public List<Restaurant> search(@RequestParam String q){return restaurants.findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(q,q);}
 @PostMapping("/restaurant/restaurants") public ResponseEntity<Restaurant> create(@Valid @RequestBody RestaurantRequest r){
  Restaurant x=new Restaurant();x.setName(r.name());x.setDescription(r.description());x.setCuisine(r.cuisine());x.setAddress(r.address());x.setOwner(current.get());x.setApproved(true);return ResponseEntity.status(201).body(restaurants.save(x));
 }
}
