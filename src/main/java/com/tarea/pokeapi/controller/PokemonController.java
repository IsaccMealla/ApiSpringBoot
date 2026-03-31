package com.tarea.pokeapi.controller;

import com.tarea.pokeapi.service.PokemonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api") 
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/pokemon/{nombre}")
    public ResponseEntity<Object> getPokemon(@PathVariable String nombre) {
        
        Map<String, Object> data = pokemonService.obtenerDatosPokemon(nombre);
        
        if (data != null) {
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Datos obtenidos exitosamente de la API externa");
            respuesta.put("pokemon", data);
            
            return ResponseEntity.ok(respuesta); 
        } 
        
 
        Map<String, String> error = new HashMap<>();
        error.put("error", "No se pudo encontrar la información en la API externa.");
        return ResponseEntity.status(404).body(error);
    }
}