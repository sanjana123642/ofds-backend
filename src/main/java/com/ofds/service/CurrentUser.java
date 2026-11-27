package com.ofds.service;
import com.ofds.model.AppUser;
import com.ofds.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
@Component
public class CurrentUser {
 private final UserRepository users;
 public CurrentUser(UserRepository users){this.users=users;}
 public AppUser get(){String email=SecurityContextHolder.getContext().getAuthentication().getName(); return users.findByEmail(email);}
}
