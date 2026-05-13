package com.example.ms_evento.controller;

import com.example.ms_evento.model.DetallePrestacionHosp;
import com.example.ms_evento.model.Hospitalizacion;
import com.example.ms_evento.service.DetallePrestacionHospService;
import com.example.ms_evento.service.HospitalizacionService;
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
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/hospitalizaciones")
public class HospitalizacionController {

    private final HospitalizacionService service;
    private final DetallePrestacionHospService detalleService;

    public HospitalizacionController(HospitalizacionService service,
                                      DetallePrestacionHospService detalleService) {
        this.service = service;
        this.detalleService = detalleService;
    }

    @GetMapping
    public List<Hospitalizacion> listar() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Hospitalizacion> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/paciente/{idPaciente}")
    public List<Hospitalizacion> porPaciente(@PathVariable Long idPaciente) {
        return service.listarPorPaciente(idPaciente);
    }

    @GetMapping("/{id}/prestaciones")
    public List<DetallePrestacionHosp> prestaciones(@PathVariable Long id) {
        return detalleService.listarPorHospitalizacion(id);
    }

    @PostMapping
    public ResponseEntity<Hospitalizacion> ingresar(@RequestBody Hospitalizacion h) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.ingresar(h));
    }

    @PostMapping("/{id}/prestaciones")
    public ResponseEntity<DetallePrestacionHosp> agregarPrestacion(
            @PathVariable Long id, @RequestBody DetallePrestacionHosp d) {
        Hospitalizacion hosp = service.buscarPorId(id);
        d.setHospitalizacion(hosp);
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleService.guardar(d));
    }

    @PatchMapping("/{id}/alta")
    public ResponseEntity<Hospitalizacion> darAlta(
            @PathVariable Long id,
            @RequestParam String fechaAlta,
            @RequestParam BigDecimal valorDia) {
        return ResponseEntity.ok(service.darAlta(id, LocalDate.parse(fechaAlta), valorDia));
    }
}
