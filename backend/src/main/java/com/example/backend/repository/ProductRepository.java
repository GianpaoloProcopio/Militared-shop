package com.example.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Map;
import com.example.backend.entity.ProductEntity;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long>{
    List<ProductEntity> findByCategoria(String categoria);
    List<ProductEntity> findByMarca(String marca);

    @Query(value = "SELECT p.*, f.url AS fotoUrl FROM prodotti p JOIN foto f ON f.id_prodotto = p.id", nativeQuery = true)
    List<Map<String, Object>> findAllWithFoto();

   @Query(value = "SELECT p.id, p.utente_uid, p.nome, p.descrizione, p.prezzo, p.categoria, p.marca, f.url AS fotoUrl " + "FROM prodotti p " + "JOIN foto f ON f.id_prodotto = p.id " + "WHERE p.id = :id", nativeQuery = true)
   ProductProjection findByIdWithFoto(@Param("id") Long id);

    interface ProductProjection {
       Long getId();
       String getUtente_uid();
       String getNome();
       String getDescrizione();
       Double getPrezzo();
       String getCategoria();
       String getMarca();
       String getFotoUrl();
    }

}

