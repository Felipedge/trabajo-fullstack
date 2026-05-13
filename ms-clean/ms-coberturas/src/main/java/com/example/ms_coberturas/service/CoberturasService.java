package com.example.ms_coberturas.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Service
public class CoberturasService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String ISAPRE_URL = "http://localhost:8083/api";
    private static final String SEGURO_URL = "http://localhost:8084/api";

    public Map<String, Object> coberturasDelPaciente(Long idPaciente) {
        Map<String, Object> resultado = new HashMap<>();
        try {
            Object afiliaciones = restTemplate.getForObject(
                    ISAPRE_URL + "/afiliaciones/paciente/" + idPaciente, Object.class);
            resultado.put("afiliacionesIsapre", afiliaciones);
        } catch (Exception e) {
            resultado.put("afiliacionesIsapre", "No disponible");
        }
        try {
            Object polizas = restTemplate.getForObject(
                    SEGURO_URL + "/polizas/paciente/" + idPaciente, Object.class);
            resultado.put("polizasSeguros", polizas);
        } catch (Exception e) {
            resultado.put("polizasSeguros", "No disponible");
        }
        return resultado;
    }
}
