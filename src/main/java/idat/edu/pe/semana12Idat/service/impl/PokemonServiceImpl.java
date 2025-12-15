package idat.edu.pe.semana12Idat.service.impl;

import idat.edu.pe.semana12Idat.adapter.PokemonAdapter;
import idat.edu.pe.semana12Idat.caller.PokemonCaller;
import idat.edu.pe.semana12Idat.dto.response.GetPokemonResponse;
import idat.edu.pe.semana12Idat.model.PokemonResponseApi;
import idat.edu.pe.semana12Idat.service.PokemonService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PokemonServiceImpl implements PokemonService {

    @Autowired
    private PokemonCaller pokemonCaller;

    @Override
    public GetPokemonResponse getPokemonByName(String name) {
        PokemonResponseApi pokemonResponseApi = pokemonCaller.getPokemonByName(name);
        GetPokemonResponse getPokemonResponse = new GetPokemonResponse();
        PokemonAdapter.buildSpeciesResponse(pokemonResponseApi,getPokemonResponse);
        return getPokemonResponse;
    }
}
