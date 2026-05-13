package com.example.ms_facturacion.controller;

import com.example.ms_facturacion.model.DetalleCuenta;
import com.example.ms_facturacion.service.DetalleCuentaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cuentas")
public class DetalleCuentaController {

    private final DetalleCuentaService service;

    public DetalleCuentaController(DetalleCuentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<DetalleCuenta> listarPendientes() {
        return service.listarPendientes();
    }

    @GetMapping("/estado/{estado}")
    public List<DetalleCuenta> porEstado(@PathVariable String estado) {
        return service.listarPorEstado(estado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleCuenta> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/hospitalizacion/{idHosp}")
    public ResponseEntity<DetalleCuenta> porHospitalizacion(@PathVariable Long idHosp) {
        return ResponseEntity.ok(service.buscarPorHospitalizacion(idHosp));
    }

    @PostMapping("/generar")
    public ResponseEntity<DetalleCuenta> generar(@RequestBody Map<String, Object> payload) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.generarDesdeHospitalizacion(payload));
    }

    @PatchMapping("/{id}/cobertura-isapre")
    public ResponseEntity<DetalleCuenta> coberturaIsapre(@PathVariable Long id,
                                                          @RequestParam BigDecimal monto) {
        return ResponseEntity.ok(service.aplicarCoberturaIsapre(id, monto));
    }

    @PatchMapping("/{id}/cobertura-seguro")
    public ResponseEntity<DetalleCuenta> coberturaSeguro(@PathVariable Long id,
                                                          @RequestParam BigDecimal monto) {
        return ResponseEntity.ok(service.aplicarCoberturaSeguro(id, monto));
    }

    @PatchMapping("/{id}/marcar-pagada")
    public ResponseEntity<DetalleCuenta> marcarPagada(@PathVariable Long id) {
        return ResponseEntity.ok(service.marcarPagada(id));
    }
}
