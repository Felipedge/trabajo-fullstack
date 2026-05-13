package com.example.ms_descuentos.service;

import com.example.ms_descuentos.model.LiquidacionSeguro;
import com.example.ms_descuentos.repository.LiquidacionSeguroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class LiquidacionSeguroService {

    private final LiquidacionSeguroRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String FACTURACION_URL = "http://localhost:8090/api";

    public LiquidacionSeguroService(LiquidacionSeguroRepository repo) {
        this.repo = repo;
    }

    public List<LiquidacionSeguro> listarPorCuenta(Long idCuenta) {
        return repo.findByIdCuenta(idCuenta);
    }

    public LiquidacionSeguro buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("LiquidacionSeguro no encontrada: " + id));
    }

    @Transactional
    public LiquidacionSeguro ejecutar(LiquidacionSeguro liq) {
        LiquidacionSeguro saved = repo.save(liq);
        try {
            restTemplate.patchForObject(
                FACTURACION_URL + "/cuentas/" + liq.getIdCuenta()
                    + "/cobertura-seguro?monto=" + liq.getMontoCubierto(),
                null, Object.class);
        } catch (Exception ignored) {}
        return saved;
    }
}
