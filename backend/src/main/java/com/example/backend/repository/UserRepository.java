package com.example.backend.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{
    Optional<UserEntity> findByUid(String uid);
}
