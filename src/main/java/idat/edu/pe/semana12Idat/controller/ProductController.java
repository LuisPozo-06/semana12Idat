package idat.edu.pe.semana12Idat.controller;

import idat.edu.pe.semana12Idat.dto.request.GetProductRequest;
import idat.edu.pe.semana12Idat.dto.response.GetProductResponse;
import idat.edu.pe.semana12Idat.entity.Product;
import idat.edu.pe.semana12Idat.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> listAll(
            @RequestHeader(name = "suscription-key", required = true) String suscriptionKey,
            @RequestHeader(name = "request-id",required = true) String requestId
    ) {
        List<Product> products = productService.listAllProduct();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/search")
    public ResponseEntity<List<GetProductResponse>> searchByNameAndStock(
            @RequestHeader(name = "suscription-key", required = true) String suscriptionKey,
            @RequestHeader(name = "request-id",required = true) String requestId,
            @Valid @RequestBody GetProductRequest getProductRequest
    ){
        List<GetProductResponse> products = productService.searchByNameAndStock(
                getProductRequest.getNameProduct(),
                getProductRequest.getStock()
        );
        return ResponseEntity.ok(products);
    }


}
