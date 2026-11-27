package com.ofds.controller;
import com.ofds.dto.ApiDtos.AddressRequest;
import com.ofds.model.Address;
import com.ofds.repository.AddressRepository;
import com.ofds.service.CurrentUser;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/addresses")
public class AddressController {
 private final AddressRepository addresses; private final CurrentUser current;
 public AddressController(AddressRepository a,CurrentUser c){addresses=a;current=c;}
 @GetMapping public List<Address> all(){return addresses.findByUserId(current.get().getId());}
 @PostMapping public ResponseEntity<Address> add(@Valid @RequestBody AddressRequest r){
  Address a=new Address();a.setLabel(r.label());a.setLine1(r.line1());a.setCity(r.city());a.setState(r.state());a.setPostalCode(r.postalCode());a.setUser(current.get());return ResponseEntity.status(201).body(addresses.save(a));
 }
}
