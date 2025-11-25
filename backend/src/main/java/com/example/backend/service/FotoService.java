package com.example.backend.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.backend.entity.FotoEntity;
import com.example.backend.repository.FotoRepository;
import java.util.List;

@Service
public class FotoService {

    @Autowired
    private FotoRepository fotoRepository;

    public FotoEntity saveFoto(FotoEntity foto){
        return fotoRepository.save(foto);
    }

    public List<FotoEntity> getFotoByProduct(Long productId){
        return fotoRepository.findByProduct(productId);
    }
}
