package com.student.wellness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.wellness.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);   // ✅ ADD THIS LINE

}