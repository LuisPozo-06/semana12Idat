package idat.edu.pe.semana12Idat.caller;

import idat.edu.pe.semana12Idat.model.PokemonResponseApi;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@AllArgsConstructor
public class PokemonCaller {
    private static final String URL = "https://pokeapi.co/api/v2/pokemon/{name}";
    private final RestTemplate restTemplate;

    public PokemonResponseApi getPokemonByName(String name){
        return restTemplate.getForObject(URL, PokemonResponseApi.class,name);
    }
}
