package com.example.ms_coberturas.controller;

import com.example.ms_coberturas.service.CoberturasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@RestController
@RequestMapping("/coberturas")
public class CoberturasController {

    private final CoberturasService service;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String ISAPRE_URL = "http://localhost:8083/api";
    private static final String SEGURO_URL = "http://localhost:8084/api";

    public CoberturasController(CoberturasService service) {
        this.service = service;
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<Map<String, Object>> coberturasDelPaciente(@PathVariable Long idPaciente) {
        return ResponseEntity.ok(service.coberturasDelPaciente(idPaciente));
    }

    @GetMapping("/isapre/afiliacion/{id}")
    public ResponseEntity<Object> obtenerAfiliacion(@PathVariable Long id) {
        return ResponseEntity.ok(restTemplate.getForObject(
                ISAPRE_URL + "/afiliaciones/" + id, Object.class));
    }

    @GetMapping("/seguro/poliza/{id}")
    public ResponseEntity<Object> obtenerPoliza(@PathVariable Long id) {
        return ResponseEntity.ok(restTemplate.getForObject(
                SEGURO_URL + "/polizas/" + id, Object.class));
    }
}
