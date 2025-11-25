package com.example.backend.dto;
import lombok.Data;

@Data
public class ProductDto {
    private Long id;
    private String utente_uid;
    private String nome;
    private String descrizione;
    private Double prezzo;
    private String categoria;
    private String marca;
    private String url;

    public ProductDto(){}

    public ProductDto(Long id, String utente_uid, String nome, String descrizione, Double prezzo, String categoria, String marca, String url) {
        this.id = id;
        this.utente_uid = utente_uid;
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.categoria = categoria;
        this.marca = marca;
        this.url = url;
    }
}
