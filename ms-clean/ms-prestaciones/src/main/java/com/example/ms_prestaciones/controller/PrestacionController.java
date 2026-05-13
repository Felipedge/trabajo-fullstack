package com.example.ms_prestaciones.controller;

import com.example.ms_prestaciones.model.Prestacion;
import com.example.ms_prestaciones.service.PrestacionService;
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
@RequestMapping("/prestaciones")
public class PrestacionController {

    private final PrestacionService service;

    public PrestacionController(PrestacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Prestacion> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestacion> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Prestacion> crear(@RequestBody Prestacion e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prestacion> actualizar(@PathVariable Long id, @RequestBody Prestacion e) {
        service.buscarPorId(id);
        e.setIdPrestacion(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/especialidad/{esp}")
    public List<Prestacion> porEspecialidad(@PathVariable String esp) {
        return service.listarPorEspecialidad(esp);
    }
}
