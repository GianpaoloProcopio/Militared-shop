package com.example.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend.entity.FotoEntity;
import java.util.List;

public interface FotoRepository extends JpaRepository<FotoEntity, Long>{
    List<FotoEntity> findByProduct(Long productId);
}