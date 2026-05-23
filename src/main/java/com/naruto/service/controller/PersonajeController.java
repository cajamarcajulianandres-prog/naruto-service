package com.naruto.service.controller;

import com.naruto.service.model.Personaje;
import com.naruto.service.service.PersonajeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personajes")
@CrossOrigin(origins = "*")
@Tag(name = "Personajes Naruto", description = "CRUD de personajes de Naruto")
public class PersonajeController {

    @Autowired
    private PersonajeService service;

    @GetMapping
    @Operation(summary = "Obtener todos los personajes")
    public List<Personaje> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener personaje por ID")
    public ResponseEntity<Personaje> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo personaje")
    public Personaje create(@RequestBody Personaje personaje) {
        return service.create(personaje);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un personaje")
    public ResponseEntity<Personaje> update(@PathVariable Long id, @RequestBody Personaje personaje) {
        return service.update(id, personaje)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un personaje")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
