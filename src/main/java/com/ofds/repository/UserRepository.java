package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface UserRepository extends JpaRepository<AppUser,Long> { AppUser findByEmail(String email); boolean existsByEmail(String email); boolean existsByPhone(String phone); }
