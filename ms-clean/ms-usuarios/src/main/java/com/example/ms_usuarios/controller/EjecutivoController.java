package com.example.ms_usuarios.controller;

import com.example.ms_usuarios.model.Ejecutivo;
import com.example.ms_usuarios.service.EjecutivoService;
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
@RequestMapping("/ejecutivo")
public class EjecutivoController {

    private final EjecutivoService service;

    public EjecutivoController(EjecutivoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ejecutivo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ejecutivo> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Ejecutivo> crear(@RequestBody Ejecutivo e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ejecutivo> actualizar(@PathVariable Long id, @RequestBody Ejecutivo e) {
        service.buscarPorId(id);
        e.setIdEjecutivo(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
