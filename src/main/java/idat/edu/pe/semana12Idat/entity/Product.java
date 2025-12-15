package idat.edu.pe.semana12Idat.entity;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "productos")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long idProduct;

    @Column(name="nombre")
    private String name;

    @Column(name="marca")
    private String branch;

    @Column(name="precio")
    private Double price;

    @Column(name="stock")
    private Integer stock;
}
