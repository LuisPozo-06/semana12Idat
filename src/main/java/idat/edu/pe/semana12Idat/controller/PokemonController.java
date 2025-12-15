package idat.edu.pe.semana12Idat.controller;


import idat.edu.pe.semana12Idat.dto.response.GetPokemonResponse;

import idat.edu.pe.semana12Idat.service.PokemonService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/pokemon")
public class PokemonController {

    @Autowired
    PokemonService pokemonService;

    @GetMapping("{name}")
    public ResponseEntity<GetPokemonResponse> getPokemon(
            @PathVariable String name){
        try {
            GetPokemonResponse getPokemonResponse = pokemonService.getPokemonByName(name);
            if (getPokemonResponse == null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            return ResponseEntity.ok(getPokemonResponse);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
