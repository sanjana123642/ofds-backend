package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface RestaurantRepository extends JpaRepository<Restaurant,Long> { List<Restaurant> findByActiveTrueAndApprovedTrue(); List<Restaurant> findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCase(String name, String cuisine); }
