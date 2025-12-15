package idat.edu.pe.semana12Idat.service.impl;

import idat.edu.pe.semana12Idat.dto.response.GetProductResponse;
import idat.edu.pe.semana12Idat.entity.Product;
import idat.edu.pe.semana12Idat.repository.ProductRepository;
import idat.edu.pe.semana12Idat.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import javax.imageio.IIOException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> listAllProduct() {
        List<Product> products = productRepository.findAll();
        logger.info("Productos encontrados: count={} , data={}", products.size(), products);
        return products;
    }

    @Override
    public List<GetProductResponse> searchByNameAndStock(String nameProduct, int stock) {
        List<GetProductResponse> results = productRepository
                .findByNameStartsWithAndStockLessThanEqualsNative(nameProduct,stock);

        if (!results.isEmpty()){
            writeResultsToFile(results);
        }
        return results;
    }

    private void writeResultsToFile(List<GetProductResponse> result){
        ObjectMapper mapper = new ObjectMapper();
        try {
            Path dir = Paths.get("D:\\idat\\proyectoprueba");
            if(Files.notExists(dir)) {
                Files.createDirectories(dir);
            }
            Path file = dir.resolve("products.json");
            mapper.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), result);
        }catch (IOException e) {
            throw new RuntimeException("Error al generar archivo json",e);
        }
    }
}
