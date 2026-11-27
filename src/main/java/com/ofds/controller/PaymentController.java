package com.ofds.controller;
import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentRepository payments; private final CurrentUser current;
 public PaymentController(PaymentRepository p,CurrentUser c){payments=p;current=c;}
 @PostMapping("/{orderId}/demo-success") public ResponseEntity<?> demoSuccess(@PathVariable Long orderId){
  Payment p=payments.findByOrderId(orderId).orElseThrow();
  if(!p.getOrder().getCustomer().getId().equals(current.get().getId()))return ResponseEntity.status(403).body("Forbidden");
  if(p.getMethod()!=PaymentMethod.ONLINE)return ResponseEntity.badRequest().body("Not an online payment");
  p.setStatus(PaymentStatus.PAID);return ResponseEntity.ok(Map.of("message","DEMO ONLY: payment marked successful","payment",payments.save(p)));
 }
}
