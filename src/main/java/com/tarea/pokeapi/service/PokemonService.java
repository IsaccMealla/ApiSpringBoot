package com.tarea.pokeapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

// La anotación @Service le dice a Spring que esta clase maneja la lógica de negocio
@Service
public class PokemonService {

    public Map<String, Object> obtenerDatosPokemon(String nombre) {
        String url = "https://pokeapi.co/api/v2/pokemon/" + nombre.toLowerCase();
        RestTemplate restTemplate = new RestTemplate();
        
        try {

            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            
            if (response != null) {
  
                Map<String, Object> pokemonData = new HashMap<>();
                pokemonData.put("nombre", response.get("name"));
                pokemonData.put("id", response.get("id"));
                pokemonData.put("altura", response.get("height"));
                pokemonData.put("peso", response.get("weight"));
                
                return pokemonData;
            }
        } catch (Exception e) {
  
            return null;
        }
        return null;
    }
}