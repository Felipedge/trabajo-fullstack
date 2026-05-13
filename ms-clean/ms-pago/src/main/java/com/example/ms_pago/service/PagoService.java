package com.example.ms_pago.service;

import com.example.ms_pago.model.Pago;
import com.example.ms_pago.repository.PagoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class PagoService {

    private final PagoRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String FACTURACION_URL = "http://localhost:8090/api";

    public PagoService(PagoRepository repo) {
        this.repo = repo;
    }

    public List<Pago> listarPorCuenta(Long idCuenta) {
        return repo.findByIdCuenta(idCuenta);
    }

    public Pago buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Pago no encontrado: " + id));
    }

    @Transactional
    public Pago registrar(Pago pago) {
        Pago saved = repo.save(pago);
        try {
            restTemplate.patchForObject(
                FACTURACION_URL + "/cuentas/" + pago.getIdCuenta() + "/marcar-pagada",
                null, Object.class);
        } catch (Exception ignored) {}
        return saved;
    }
}
