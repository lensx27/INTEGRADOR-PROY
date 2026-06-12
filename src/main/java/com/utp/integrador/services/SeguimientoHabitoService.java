package com.utp.integrador.services;

import com.utp.integrador.models.SeguimientoHabito;
import com.utp.integrador.repositories.SeguimientoHabitoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeguimientoHabitoService {

    private final SeguimientoHabitoRepository seguimientoHabitoRepository;

    public SeguimientoHabitoService(SeguimientoHabitoRepository seguimientoHabitoRepository) {
        this.seguimientoHabitoRepository = seguimientoHabitoRepository;
    }

    public List<SeguimientoHabito> listar() {
        return seguimientoHabitoRepository.findAll();
    }

    public SeguimientoHabito buscarPorId(Long id) {
        return seguimientoHabitoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Seguimiento no encontrado"));
    }

    public SeguimientoHabito guardar(SeguimientoHabito seguimientoHabito) {
        return seguimientoHabitoRepository.save(seguimientoHabito);
    }

    public void eliminar(Long id) {
        seguimientoHabitoRepository.deleteById(id);
    }
}
