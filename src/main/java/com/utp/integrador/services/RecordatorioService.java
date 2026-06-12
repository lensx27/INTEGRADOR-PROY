package com.utp.integrador.services;

import com.utp.integrador.models.Recordatorio;
import com.utp.integrador.repositories.RecordatorioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecordatorioService {

    private final RecordatorioRepository recordatorioRepository;

    public RecordatorioService(RecordatorioRepository recordatorioRepository) {
        this.recordatorioRepository = recordatorioRepository;
    }

    public List<Recordatorio> listar() {
        return recordatorioRepository.findAll();
    }

    public Recordatorio buscarPorId(Long id) {
        return recordatorioRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Recordatorio no encontrado"));
    }

    public Recordatorio guardar(Recordatorio recordatorio) {
        return recordatorioRepository.save(recordatorio);
    }

    public void eliminar(Long id) {
        recordatorioRepository.deleteById(id);
    }
}
