package com.example.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.backend.entity.FotoEntity;
import com.example.backend.service.FotoService;

@RestController
@RequestMapping("/api/foto")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class FotoController {
    @Autowired
    private FotoService fotoService;

    @PostMapping("/add")
    public ResponseEntity<?> saveFoto(@RequestBody FotoEntity fotoEntity){
        FotoEntity newFoto = fotoService.saveFoto(fotoEntity);
        return ResponseEntity.ok(newFoto);
    }

    @PostMapping("/get")
    public ResponseEntity<?> getFotoByProduct(Long product){
        List<FotoEntity> foto = fotoService.getFotoByProduct(product);
        return ResponseEntity.ok(foto);
    } 
}
