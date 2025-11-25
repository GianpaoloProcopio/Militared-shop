package com.example.backend.service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.entity.UserEntity;
import com.example.backend.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository useRepository;

    public UserEntity register(UserEntity user){

        Optional<UserEntity> existingUser = useRepository.findByUid(user.getUid());

        if(existingUser.isPresent()){
            throw new RuntimeException("Utente già registrato");
        }
        
        return useRepository.save(user);
    }

    public UserEntity findByUid(String uid) {
        return useRepository.findByUid(uid).orElseThrow(() -> new RuntimeException("Utente non trovato"));
    }

    public boolean existsByUid(String uid){
        return useRepository.findByUid(uid).isPresent();
    }
}
