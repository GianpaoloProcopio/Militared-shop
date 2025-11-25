package com.example.backend.dto;
import com.example.backend.entity.UserEntity;
import lombok.Data;

@Data
public class UserDto {
    private String uid;
    private String nome;
    private String cognome;

    public UserDto(UserEntity userEntity){
        this.uid = userEntity.getUid();
        this.nome = userEntity.getNome();
        this.cognome = userEntity.getCognome();
    }

    public UserDto() {}
}
