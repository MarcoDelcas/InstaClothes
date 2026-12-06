package com.instaclothes.tiendaapi.product;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping("/api")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping("/products")
    public List<ProductResponse> getAll(){
        return service.getAll();
    }
    
    @GetMapping("/products/{id}")
    public ProductResponse getById(@PathVariable Long id){
        return service.getById(id);
    }
    
    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest req) {
        return service.create(req);
    }

    @PutMapping("/products/{id}")
    public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest req) {
        return service.update(id, req);
    }
    
    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
    
}
