package com.example.ms_descuentos.service;

import com.example.ms_descuentos.model.LiquidacionIsapre;
import com.example.ms_descuentos.repository.LiquidacionIsapreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class LiquidacionIsapreService {

    private final LiquidacionIsapreRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String FACTURACION_URL = "http://localhost:8090/api";

    public LiquidacionIsapreService(LiquidacionIsapreRepository repo) {
        this.repo = repo;
    }

    public List<LiquidacionIsapre> listarPorCuenta(Long idCuenta) {
        return repo.findByIdCuenta(idCuenta);
    }

    public LiquidacionIsapre buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("LiquidacionIsapre no encontrada: " + id));
    }

    @Transactional
    public LiquidacionIsapre ejecutar(LiquidacionIsapre liq) {
        LiquidacionIsapre saved = repo.save(liq);
        try {
            restTemplate.patchForObject(
                FACTURACION_URL + "/cuentas/" + liq.getIdCuenta()
                    + "/cobertura-isapre?monto=" + liq.getMontoCubierto(),
                null, Object.class);
        } catch (Exception ignored) {}
        return saved;
    }
}
