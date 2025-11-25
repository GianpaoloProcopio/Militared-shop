package com.example.backend.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import com.example.backend.dto.ProductDto;
import com.example.backend.entity.ProductEntity;
import com.example.backend.service.ProductService;
import java.util.List;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<?> saveProduct(@RequestBody ProductEntity product){

        System.out.println(product.getUtente_uid());

        ProductEntity newProduct = productService.saveProduct(product);
        return ResponseEntity.ok(newProduct);
    }

    @PostMapping("/get")
    public ResponseEntity<?> getAllProduct(){

        List<ProductEntity> prodotti = productService.getAllProduct();

        if(prodotti.isEmpty()){
            return ResponseEntity.ok(Map.of("message", "Nessun prodotto trovato"));
        }

        return ResponseEntity.ok(prodotti);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getProductByIdWithFoto(@PathVariable Long id){
        ProductDto product = productService.getByIdWithFoto(id);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/get-all")
    public ResponseEntity<?> getAllProductWithFoto(){
        List<Map<String, Object>> prodotti = productService.getAllProductWithFoto();

        if(prodotti.isEmpty()){
            return ResponseEntity.ok(Map.of("message", "Nessun prodotto trovato"));
        }

        return ResponseEntity.ok(prodotti);
    }
}
