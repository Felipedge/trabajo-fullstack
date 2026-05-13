package com.example.ms_direccion.controller;

import com.example.ms_direccion.model.Comuna;
import com.example.ms_direccion.service.ComunaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/comunas")
public class ComunaController {

    private final ComunaService service;

    public ComunaController(ComunaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Comuna> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comuna> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/ciudad/{idCiudad}")
    public List<Comuna> porCiudad(@PathVariable Long idCiudad) {
        return service.listarPorCiudad(idCiudad);
    }

    @PostMapping
    public ResponseEntity<Comuna> crear(@RequestBody Comuna comuna) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(comuna));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comuna> actualizar(@PathVariable Long id, @RequestBody Comuna comuna) {
        service.buscarPorId(id);
        comuna.setIdComuna(id);
        return ResponseEntity.ok(service.guardar(comuna));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
