package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface OrderRepository extends JpaRepository<FoodOrder,Long> { List<FoodOrder> findByCustomerIdOrderByCreatedAtDesc(Long customerId); List<FoodOrder> findByRestaurantIdOrderByCreatedAtDesc(Long restaurantId); }
