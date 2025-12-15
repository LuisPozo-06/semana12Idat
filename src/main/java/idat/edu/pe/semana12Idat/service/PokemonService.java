package idat.edu.pe.semana12Idat.service;

import idat.edu.pe.semana12Idat.dto.response.GetPokemonResponse;

public interface PokemonService {
    GetPokemonResponse getPokemonByName(String name);
}
