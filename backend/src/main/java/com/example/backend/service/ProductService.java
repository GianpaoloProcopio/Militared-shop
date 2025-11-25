package com.example.backend.service;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.backend.entity.ProductEntity;
import com.example.backend.repository.ProductRepository;
import com.example.backend.dto.ProductDto;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public ProductEntity saveProduct(ProductEntity product){
        return productRepository.save(product);
    }

    public List<ProductEntity> getAllProduct(){
        return productRepository.findAll();
    }

    public List<ProductEntity> getProductByMarca(String m){
        return productRepository.findByMarca(m);
    }

    public ProductEntity getById(Long id){
        return productRepository.findById(id).orElseThrow( () -> new RuntimeException("Prodotto non trovato"));
    }

    public boolean existsByid(Long id){
        return productRepository.findById(id).isPresent();
    }

    public List<Map<String, Object>> getAllProductWithFoto(){
        return productRepository.findAllWithFoto();
    }

    public ProductDto getByIdWithFoto(Long id){
        var response = productRepository.findByIdWithFoto(id);

        if(response == null){
            return null;
        }

        ProductDto product = new ProductDto();
        product.setId(id);
        product.setUtente_uid(response.getUtente_uid());
        product.setNome(response.getNome());
        product.setDescrizione(response.getDescrizione());
        product.setPrezzo(response.getPrezzo());
        product.setCategoria(response.getCategoria());
        product.setMarca(response.getMarca());
        product.setUrl(response.getFotoUrl());

        return product;
    }
}

