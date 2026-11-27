package com.ofds.repository;
import com.ofds.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface AddressRepository extends JpaRepository<Address,Long> { List<Address> findByUserId(Long userId); }
