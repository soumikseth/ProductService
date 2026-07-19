package dev.smk4j.SpringAppProductDemo.service;

import dev.smk4j.SpringAppProductDemo.Repository.ProductRepository;
import dev.smk4j.SpringAppProductDemo.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo; // Injecting the repository

    public List<Product> getAllProducts() {
        return repo.findAll(); // Fetches all rows from the database
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId) // findById returns an Optional automatically
                .orElse(new Product(0, "Product not found", 0));
    }

    public void addProduct(Product product) {
        repo.save(product); // Inserts a new row into the database
    }

    public Product updateProductById(int prodId, Product product) {
        // If the ID already exists, .save() updates the record instead of inserting a new one
        if (repo.existsById(prodId)) {
            product.setProductId(prodId); // Ensure the ID matches
            return repo.save(product);
        }
        return null;
    }

    public void deleteProductById(int prodId) {
        repo.deleteById(prodId); // Deletes the row matching the ID
    }
}
