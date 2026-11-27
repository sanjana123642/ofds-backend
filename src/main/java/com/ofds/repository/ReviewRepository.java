package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ReviewRepository extends JpaRepository<Review,Long> { boolean existsByOrderId(Long orderId); List<Review> findByOrderRestaurantId(Long restaurantId); }
