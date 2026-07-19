package dev.smk4j.SpringAppProductDemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {

    @Id
    private int productId;
    private String productName;
    private int productPrice;

}
