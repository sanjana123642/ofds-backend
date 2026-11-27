
package com.ofds.controller;

import com.ofds.model.*;
import com.ofds.repository.*;
import com.ofds.service.CurrentUser;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/delivery")
public class DeliveryController {

    private final OrderRepository orders;
    private final CurrentUser current;
    private final UserRepository users;

    public DeliveryController(
            OrderRepository o,
            CurrentUser c,
            UserRepository u) {
        orders = o;
        current = c;
        users = u;
    }

    // View available orders
    @GetMapping("/available")
    public List<FoodOrder> available() {
        return orders.findAll().stream()
                .filter(o ->
                        o.getStatus() == OrderStatus.PICKED_UP
                        && o.getDeliveryPartner() == null)
                .toList();
    }

    // Accept delivery assignment
    @PostMapping("/orders/{id}/accept")
    public ResponseEntity<?> accept(@PathVariable Long id) {

        FoodOrder o = orders.findById(id).orElseThrow();

        if (o.getStatus() != OrderStatus.PICKED_UP
                || o.getDeliveryPartner() != null) {
            return ResponseEntity.badRequest()
                    .body("Order not available");
        }

        o.setDeliveryPartner(current.get());

        return ResponseEntity.ok(orders.save(o));
    }

    // Update delivery status
    @PutMapping("/orders/{id}/status")
    public ResponseEntity<?> status(
            @PathVariable Long id,
            @RequestBody String status) {

        FoodOrder o = orders.findById(id).orElseThrow();

        if (o.getDeliveryPartner() == null
                || !o.getDeliveryPartner().getId()
                .equals(current.get().getId())) {

            return ResponseEntity.status(403)
                    .body("Not assigned to you");
        }

        // Convert request string to OrderStatus
        OrderStatus s;

        try {
            s = OrderStatus.valueOf(
                    status.replace("\"", "")
                          .trim()
                          .toUpperCase()
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body("Invalid order status");
        }

        if (s != OrderStatus.OUT_FOR_DELIVERY
                && s != OrderStatus.DELIVERED) {

            return ResponseEntity.badRequest()
                    .body("Only OUT_FOR_DELIVERY or DELIVERED allowed");
        }

        if (s == OrderStatus.OUT_FOR_DELIVERY
                && o.getStatus() != OrderStatus.PICKED_UP) {

            return ResponseEntity.badRequest()
                    .body("Order must be picked up first");
        }

        if (s == OrderStatus.DELIVERED
                && o.getStatus() != OrderStatus.OUT_FOR_DELIVERY) {

            return ResponseEntity.badRequest()
                    .body("Order must be out for delivery first");
        }

        o.setStatus(s);

        return ResponseEntity.ok(orders.save(o));
    }
}
