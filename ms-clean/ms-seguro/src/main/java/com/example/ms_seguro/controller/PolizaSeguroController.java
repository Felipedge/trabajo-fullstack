package com.example.ms_seguro.controller;

import com.example.ms_seguro.model.PolizaSeguro;
import com.example.ms_seguro.service.PolizaSeguroService;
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
@RequestMapping("/polizas")
public class PolizaSeguroController {

    private final PolizaSeguroService service;

    public PolizaSeguroController(PolizaSeguroService service) {
        this.service = service;
    }

    @GetMapping
    public List<PolizaSeguro> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolizaSeguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<PolizaSeguro> crear(@RequestBody PolizaSeguro e) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolizaSeguro> actualizar(@PathVariable Long id, @RequestBody PolizaSeguro e) {
        service.buscarPorId(id);
        e.setIdPoliza(id);
        return ResponseEntity.ok(service.guardar(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/paciente/{idPaciente}")
    public List<PolizaSeguro> porPaciente(@PathVariable Long idPaciente) {
        return service.listarPorPaciente(idPaciente);
    }
}
