package com.example.ms_isapre.controller;

import com.example.ms_isapre.model.EjecutivoIsapre;
import com.example.ms_isapre.service.EjecutivoIsapreService;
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
@RequestMapping("/ejecutivos-isapre")
public class EjecutivoIsapreController {

    private final EjecutivoIsapreService service;

    public EjecutivoIsapreController(EjecutivoIsapreService service) {
        this.service = service;
    }

    @GetMapping
    public List<EjecutivoIsapre> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EjecutivoIsapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EjecutivoIsapre> crear(@RequestBody EjecutivoIsapre e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EjecutivoIsapre> actualizar(@PathVariable Long id, @RequestBody EjecutivoIsapre e) {
        service.buscarPorId(id);
        e.setIdEjecutivoIsapre(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
