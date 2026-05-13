package com.example.ms_isapre.controller;

import com.example.ms_isapre.model.AfiliacionIsapre;
import com.example.ms_isapre.service.AfiliacionIsapreService;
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
@RequestMapping("/afiliaciones")
public class AfiliacionIsapreController {

    private final AfiliacionIsapreService service;

    public AfiliacionIsapreController(AfiliacionIsapreService service) {
        this.service = service;
    }

    @GetMapping
    public List<AfiliacionIsapre> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AfiliacionIsapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AfiliacionIsapre> crear(@RequestBody AfiliacionIsapre e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AfiliacionIsapre> actualizar(@PathVariable Long id, @RequestBody AfiliacionIsapre e) {
        service.buscarPorId(id);
        e.setIdAfiliacion(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/paciente/{idPaciente}")
    public List<AfiliacionIsapre> porPaciente(@PathVariable Long idPaciente) {
        return service.listarPorPaciente(idPaciente);
    }
}
