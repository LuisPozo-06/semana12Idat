package idat.edu.pe.semana12Idat.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

public class GetProductRequest {
    @NotBlank(message = "nameProduct es obligatorio")
    private String nameProduct;

    @NotNull(message = "stock es obligatorio")
    private Integer stock;

    public String getNameProduct() {
        return nameProduct;
    }

    public void setNameProduct(String nameProduct) {
        this.nameProduct = nameProduct;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
