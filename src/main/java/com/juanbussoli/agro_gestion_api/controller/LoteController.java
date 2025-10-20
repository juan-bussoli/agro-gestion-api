package com.juanbussoli.agro_gestion_api.controller;


import com.juanbussoli.agro_gestion_api.model.EstadoLote;
import com.juanbussoli.agro_gestion_api.model.Lote;
import com.juanbussoli.agro_gestion_api.repository.LoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lotes")
public class LoteController {

    @Autowired // Inyección de dependencias
    private LoteRepository loteRepository;

    // Endpoint 1: Crear un lote nuevo (POST)
    @PostMapping
    public ResponseEntity<Lote> crearLote(@RequestBody Lote lote) {
        Lote loteGuardado = loteRepository.save(lote);
        return new ResponseEntity<>(loteGuardado, HttpStatus.CREATED);
    }

    // Endpoint 2: Obtener todos los lotes (GET)
    @GetMapping
    public List<Lote> obtenerTodosLosLotes() {
        return loteRepository.findAll();
    }

    // Endpoint 3: Obtener un lote por ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Lote> obtenerLotePorId(@PathVariable Long id) {
        return loteRepository.findById(id)
                .map(lote -> new ResponseEntity<>(lote, HttpStatus.OK)) // 200 OK
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); // 404 Not Found
    }

    // Endpoint 4: Actualizar el estado de un lote (PUT)
    @PutMapping("/{id}/estado")
    public ResponseEntity<Lote> actualizarEstado(@PathVariable Long id, @RequestBody String nuevoEstadoStr) {

        EstadoLote nuevoEstado;
        try {
            // Convertimos el String a nuestro Enum
            // Limpiamos el string por si viene con comillas del JSON
            String estadoLimpio = nuevoEstadoStr.replace("\"", "");

            // Convertimos el String LIMPIO a nuestro Enum
            nuevoEstado = EstadoLote.valueOf(estadoLimpio.toUpperCase());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // 400 Bad Request
        }

        return loteRepository.findById(id)
                .map(lote -> {
                    lote.setEstado(nuevoEstado);
                    Lote loteActualizado = loteRepository.save(lote);
                    return new ResponseEntity<>(loteActualizado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

}
