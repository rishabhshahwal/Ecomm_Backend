package com.cfs.Ecom.repo;

import com.cfs.Ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

    User findByEmail(String email);  // needed for login
}