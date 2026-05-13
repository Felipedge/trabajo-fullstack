package com.example.ms_seguro.controller;

import com.example.ms_seguro.model.EjecutivoSeguro;
import com.example.ms_seguro.service.EjecutivoSeguroService;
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
@RequestMapping("/ejecutivos-seguro")
public class EjecutivoSeguroController {

    private final EjecutivoSeguroService service;

    public EjecutivoSeguroController(EjecutivoSeguroService service) {
        this.service = service;
    }

    @GetMapping
    public List<EjecutivoSeguro> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjecutivoSeguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EjecutivoSeguro> crear(@RequestBody EjecutivoSeguro e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EjecutivoSeguro> actualizar(@PathVariable Long id, @RequestBody EjecutivoSeguro e) {
        service.buscarPorId(id);
        e.setIdEjecutivoSeguro(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
