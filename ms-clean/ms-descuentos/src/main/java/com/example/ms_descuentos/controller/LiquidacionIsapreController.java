package com.example.ms_descuentos.controller;

import com.example.ms_descuentos.model.LiquidacionIsapre;
import com.example.ms_descuentos.service.LiquidacionIsapreService;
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
@RequestMapping("/liquidaciones-isapre")
public class LiquidacionIsapreController {

    private final LiquidacionIsapreService service;

    public LiquidacionIsapreController(LiquidacionIsapreService service) {
        this.service = service;
    }

    @GetMapping("/cuenta/{idCuenta}")
    public List<LiquidacionIsapre> porCuenta(@PathVariable Long idCuenta) {
        return service.listarPorCuenta(idCuenta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LiquidacionIsapre> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<LiquidacionIsapre> ejecutar(@RequestBody LiquidacionIsapre liq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.ejecutar(liq));
    }
}
