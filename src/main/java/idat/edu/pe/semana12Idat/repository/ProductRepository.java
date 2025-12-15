package idat.edu.pe.semana12Idat.repository;

import idat.edu.pe.semana12Idat.dto.response.GetProductResponse;
import idat.edu.pe.semana12Idat.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findAll();

    @Query(value = "SELECT nombre,marca,precio,stock,descripcion FROM productos p " +
            "inner join categorias c " +
            "on p.id_categoria=c.id_categoria " +
            "WHERE p.nombre LIKE CONCAT(:prefix, '%') AND p.stock <= :stock ",nativeQuery = true)
    List<GetProductResponse> findByNameStartsWithAndStockLessThanEqualsNative(
            @Param("prefix") String prefix,
            @Param("stock") int stock
    );
}
