package com.ofds.controller;
import com.ofds.dto.ApiDtos.*;
import com.ofds.model.*;
import com.ofds.repository.UserRepository;
import com.ofds.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r){
  if(users.existsByEmail(r.email())) return ResponseEntity.badRequest().body("Email already registered");
  if(r.phone()!=null&&!r.phone().isBlank()&&users.existsByPhone(r.phone())) return ResponseEntity.badRequest().body("Phone already registered");
  Role role; try{role= r.role()==null?Role.CUSTOMER:Role.valueOf(r.role().toUpperCase());}catch(Exception ex){return ResponseEntity.badRequest().body("Invalid role");}
  if(role==Role.ADMIN) return ResponseEntity.status(403).body("Admin accounts must be provisioned by the system administrator");
  AppUser u=new AppUser();u.setName(r.name());u.setEmail(r.email().toLowerCase());u.setPhone(r.phone());u.setPassword(encoder.encode(r.password()));u.setRole(role);users.save(u);
  return ResponseEntity.status(201).body(new AuthResponse(jwt.generate(u.getEmail(),role.name()),u.getId(),u.getName(),u.getEmail(),role.name()));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r){
  AppUser u=users.findByEmail(r.email().toLowerCase());
  if(u==null||!encoder.matches(r.password(),u.getPassword())||!u.isActive())return ResponseEntity.status(401).body("Invalid credentials or inactive account");
  return ResponseEntity.ok(new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),u.getId(),u.getName(),u.getEmail(),u.getRole().name()));
 }
}
