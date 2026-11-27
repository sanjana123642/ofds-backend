package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface MenuItemRepository extends JpaRepository<MenuItem,Long> { List<MenuItem> findByRestaurantIdAndAvailableTrue(Long restaurantId); List<MenuItem> findByNameContainingIgnoreCaseAndAvailableTrue(String name); }
