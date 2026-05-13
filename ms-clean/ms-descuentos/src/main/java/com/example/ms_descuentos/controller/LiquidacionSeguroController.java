package com.example.ms_descuentos.controller;

import com.example.ms_descuentos.model.LiquidacionSeguro;
import com.example.ms_descuentos.service.LiquidacionSeguroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/liquidaciones-seguro")
public class LiquidacionSeguroController {

    private final LiquidacionSeguroService service;

    public LiquidacionSeguroController(LiquidacionSeguroService service) {
        this.service = service;
    }

    @GetMapping("/cuenta/{idCuenta}")
    public List<LiquidacionSeguro> porCuenta(@PathVariable Long idCuenta) {
        return service.listarPorCuenta(idCuenta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LiquidacionSeguro> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<LiquidacionSeguro> ejecutar(@RequestBody LiquidacionSeguro liq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.ejecutar(liq));
    }
}
