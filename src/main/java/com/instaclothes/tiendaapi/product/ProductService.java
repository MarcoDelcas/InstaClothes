package com.instaclothes.tiendaapi.product;

import java.util.List;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>(List.of(
        new Product(1L, "Playera basica", new BigDecimal("299.99"),10,"M","Negro",true),
        new Product(2L, "Playera premium", new BigDecimal("299.99"),10,"G","Negro",true),
        new Product(3L, "Playera media", new BigDecimal("299.99"),10,"XL","Negro",true)
    ));

    private Long contador = 4L;

    public ProductResponse response(Product p){
        return new ProductResponse(
            p.id(),
            p.name(),
            p.price(),
            p.stock(),
            p.size(),
            p.color()
        );
    }

    public ProductRequest request(Product p){
        return new ProductRequest(
            p.name(),
            p.price(),
            p.stock(),
            p.size(),
            p.color()
        );
    }

    public List<ProductResponse> getAll(){
        return products.stream()
            .map(this::response)
            .toList();
    }

    public ProductResponse getById(Long id){
        return products.stream()
            .filter(p -> p.id().equals(id))
            .findFirst()
            .map(this::response)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    
    public ProductResponse create(ProductRequest req){
        boolean status = true;
        Product product = new Product(
            contador,
            req.getName(),
            req.getPrice(),
            req.getStock(),
            req.getSize(),
            req.getColor(),
            status
        );
        contador++;
        products.add(product);
        return response(product);
    }

    
    public ProductResponse update(Long id, ProductRequest req){
        for(int i=0;i<products.size();i++){
            Product current = products.get(i);

            if(current.id().equals(id)){
                Product product = new Product(
                    id,
                    req.getName(),
                    req.getPrice(),
                    req.getStock(),
                    req.getSize(),
                    req.getColor(),
                    current.active()
                );
                products.set(i,product);
                return response(product);
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);

    }

    public void delete (Long id){
        boolean deleted = products.removeIf(p -> p.id().equals(id));

        if(!deleted){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

}
