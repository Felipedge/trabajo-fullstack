package com.example.ms_evento.service;

import com.example.ms_evento.model.DetallePrestacionHosp;
import com.example.ms_evento.model.Hospitalizacion;
import com.example.ms_evento.repository.DetallePrestacionHospRepository;
import com.example.ms_evento.repository.HospitalizacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HospitalizacionService {

    private final HospitalizacionRepository repo;
    private final DetallePrestacionHospRepository detalleRepo;
    private final RestTemplate restTemplate = new RestTemplate();

    private static final String CLINICA_URL     = "http://localhost:8086/api";
    private static final String FACTURACION_URL = "http://localhost:8090/api";

    public HospitalizacionService(HospitalizacionRepository repo,
                                   DetallePrestacionHospRepository detalleRepo) {
        this.repo = repo;
        this.detalleRepo = detalleRepo;
    }

    public List<Hospitalizacion> listarTodas() {
        return repo.findAll();
    }

    public Hospitalizacion buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Hospitalizacion no encontrada: " + id));
    }

    public List<Hospitalizacion> listarPorPaciente(Long idPaciente) {
        return repo.findByIdPaciente(idPaciente);
    }

    @Transactional
    public Hospitalizacion ingresar(Hospitalizacion h) {
        h.setEstado("EN_CURSO");
        h.setFechaIngreso(LocalDate.now());
        Hospitalizacion saved = repo.save(h);
        try {
            restTemplate.patchForObject(
                CLINICA_URL + "/habitaciones/" + h.getIdHabitacion() + "/estado?estado=OCUPADA",
                null, Object.class);
        } catch (Exception ignored) {}
        return saved;
    }

    @Transactional
    public Hospitalizacion darAlta(Long id, LocalDate fechaAlta, BigDecimal valorDia) {
        Hospitalizacion h = buscarPorId(id);
        h.setFechaAlta(fechaAlta);
        h.setEstado("FINALIZADA");
        long dias = fechaAlta.toEpochDay() - h.getFechaIngreso().toEpochDay();
        h.setDiasCama((int) Math.max(1, dias));
        repo.save(h);
        try {
            restTemplate.patchForObject(
                CLINICA_URL + "/habitaciones/" + h.getIdHabitacion() + "/estado?estado=DISPONIBLE",
                null, Object.class);
        } catch (Exception ignored) {}
        List<DetallePrestacionHosp> detalles =
                detalleRepo.findByHospitalizacionIdHospitalizacion(id);
        BigDecimal subtotalPrestaciones = detalles.stream()
                .map(DetallePrestacionHosp::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal subtotalCama  = valorDia.multiply(BigDecimal.valueOf(h.getDiasCama()));
        BigDecimal totalBruto    = subtotalPrestaciones.add(subtotalCama).add(valorDia);
        Map<String, Object> payload = new HashMap<>();
        payload.put("idHospitalizacion",    h.getIdHospitalizacion());
        payload.put("subtotalPrestaciones", subtotalPrestaciones);
        payload.put("subtotalDiasCama",     subtotalCama);
        payload.put("subtotalHabitacion",   valorDia);
        payload.put("totalBruto",           totalBruto);
        try {
            restTemplate.postForObject(FACTURACION_URL + "/cuentas/generar", payload, Object.class);
        } catch (Exception ignored) {}
        return h;
    }
}
