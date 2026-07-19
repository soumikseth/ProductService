package dev.smk4j.SpringAppProductDemo.Repository;

import dev.smk4j.SpringAppProductDemo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
}