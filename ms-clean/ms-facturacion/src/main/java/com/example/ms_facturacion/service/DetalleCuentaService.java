package com.example.ms_facturacion.service;

import com.example.ms_facturacion.model.DetalleCuenta;
import com.example.ms_facturacion.repository.DetalleCuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class DetalleCuentaService {

    private final DetalleCuentaRepository repo;

    public DetalleCuentaService(DetalleCuentaRepository repo) {
        this.repo = repo;
    }

    public DetalleCuenta buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada: " + id));
    }

    public DetalleCuenta buscarPorHospitalizacion(Long idHosp) {
        return repo.findByIdHospitalizacion(idHosp)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada para hospitalizacion: " + idHosp));
    }

    public List<DetalleCuenta> listarPendientes() {
        return repo.findByEstado("PENDIENTE");
    }

    public List<DetalleCuenta> listarPorEstado(String estado) {
        return repo.findByEstado(estado);
    }

    @Transactional
    public DetalleCuenta generarDesdeHospitalizacion(Map<String, Object> payload) {
        DetalleCuenta c = new DetalleCuenta();
        c.setIdHospitalizacion(Long.parseLong(payload.get("idHospitalizacion").toString()));
        c.setSubtotalPrestaciones(new BigDecimal(payload.get("subtotalPrestaciones").toString()));
        c.setSubtotalDiasCama(new BigDecimal(payload.get("subtotalDiasCama").toString()));
        c.setSubtotalHabitacion(new BigDecimal(payload.get("subtotalHabitacion").toString()));
        c.setTotalBruto(new BigDecimal(payload.get("totalBruto").toString()));
        c.setTotalPaciente(c.getTotalBruto());
        return repo.save(c);
    }

    @Transactional
    public DetalleCuenta aplicarCoberturaIsapre(Long idCuenta, BigDecimal monto) {
        DetalleCuenta c = buscarPorId(idCuenta);
        c.setCoberturaIsapre(monto);
        recalcular(c);
        return repo.save(c);
    }

    @Transactional
    public DetalleCuenta aplicarCoberturaSeguro(Long idCuenta, BigDecimal monto) {
        DetalleCuenta c = buscarPorId(idCuenta);
        c.setCoberturaSeguro(monto);
        recalcular(c);
        return repo.save(c);
    }

    @Transactional
    public DetalleCuenta marcarPagada(Long idCuenta) {
        DetalleCuenta c = buscarPorId(idCuenta);
        c.setEstado("PAGADA");
        return repo.save(c);
    }

    private void recalcular(DetalleCuenta c) {
        BigDecimal total = c.getTotalBruto()
                .subtract(c.getCoberturaIsapre())
                .subtract(c.getCoberturaSeguro());
        c.setTotalPaciente(total.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : total);
    }
}
