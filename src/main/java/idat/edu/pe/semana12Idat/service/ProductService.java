package idat.edu.pe.semana12Idat.service;

import idat.edu.pe.semana12Idat.dto.response.GetProductResponse;
import idat.edu.pe.semana12Idat.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> listAllProduct();
    List<GetProductResponse> searchByNameAndStock(String nameProduct, int stock);
}
