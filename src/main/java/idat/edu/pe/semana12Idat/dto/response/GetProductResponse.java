package idat.edu.pe.semana12Idat.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GetProductResponse {
    private String name;
    private String branch;
    private double price;
    private int stock;
    private String description;
}
