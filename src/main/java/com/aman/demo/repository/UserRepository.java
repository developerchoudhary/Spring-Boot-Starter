package com.aman.demo.repository;


import com.aman.demo.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByDeletedAtIsNull(Pageable pageable);

    Page<User> findByNameContainingIgnoreCaseAndDeletedAtIsNull(String name, Pageable pageable);

    Optional<User> findByIdAndDeletedAtIsNull(Long id);
}
