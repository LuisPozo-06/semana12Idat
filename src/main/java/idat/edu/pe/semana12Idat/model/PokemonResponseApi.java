package idat.edu.pe.semana12Idat.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PokemonResponseApi {
    private List<Object> abilities;
    private int base_experiencie;
    private Object cries;
    private List<Object> forms;
    private List<Object> game_indices;
    private List<Object> held_items;
    private int id;
    private boolean is_default;
    private String location_area_encounters;
    private List<Object> moves;
    private String name;
    private int order;
    private List<Object> past_abilities;
    private List<Object> past_types;
    private Species species;
    private Object sprites;
    private List<Object> stats;
    private List<Object> types;
    private int weight;
}
