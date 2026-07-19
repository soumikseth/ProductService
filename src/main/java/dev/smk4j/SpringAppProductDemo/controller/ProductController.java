package dev.smk4j.SpringAppProductDemo.controller;

import dev.smk4j.SpringAppProductDemo.model.Product;
import dev.smk4j.SpringAppProductDemo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;


    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/products/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return  productService.getProductById(prodId);
    }

    @PostMapping("/products")
    public void addProducts(@RequestBody Product product){
        productService.addProduct(product);

    }

    @PutMapping("/products/{prodId}")
    public Product updateProductById(@PathVariable int prodId, @RequestBody Product product){
        return  productService.updateProductById(prodId, product);
    }

    @DeleteMapping("/products/{prodId}")
    public void DeleteProductById(@PathVariable int prodId){
        productService.deleteProductById(prodId);
    }


}
