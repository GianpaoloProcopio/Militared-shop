package com.example.backend.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "utenti")
@Data
public class UserEntity {

    @Id
    @Column(unique = true, nullable = false)
    private String uid;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;
}
