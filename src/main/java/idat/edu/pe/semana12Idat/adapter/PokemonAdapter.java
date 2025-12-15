package idat.edu.pe.semana12Idat.adapter;

import idat.edu.pe.semana12Idat.dto.response.GetPokemonResponse;
import idat.edu.pe.semana12Idat.model.PokemonResponseApi;

public class PokemonAdapter {
    public static void buildSpeciesResponse(PokemonResponseApi pokemonResponseApi,
                                            GetPokemonResponse getPokemonResponse){
        getPokemonResponse.setName(pokemonResponseApi.getSpecies().getName());
        getPokemonResponse.setUrl(pokemonResponseApi.getSpecies().getUrl());
    }

}
