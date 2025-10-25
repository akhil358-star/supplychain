package org.example.product;

import org.example.product.entity.Product;
import org.example.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Bootstrap implements CommandLineRunner {
    private final ProductRepository repo;
    public Bootstrap(ProductRepository repo){ this.repo = repo; }
    @Override
    public void run(String... args) throws Exception {
        if(repo.count() == 0){
            repo.save(new Product(null, "Generic Soap", 100, 1.5));
            repo.save(new Product(null, "Generic Shampoo", 50, 4.0));
            repo.save(new Product(null, "Deodorant", 200, 3.0));
        }
    }
}
