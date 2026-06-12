package com.utp.integrador.services;

import com.utp.integrador.models.Habito;
import com.utp.integrador.repositories.HabitoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitoService {

    private final HabitoRepository habitoRepository;

    public HabitoService(HabitoRepository habitoRepository) {
        this.habitoRepository = habitoRepository;
    }

    public List<Habito> listar() {
        return habitoRepository.findAll();
    }

    public Habito buscarPorId(Long id) {
        return habitoRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Habito no encontrado"));
    }

    public Habito guardar(Habito habito) {
        return habitoRepository.save(habito);
    }

    public void eliminar(Long id) {
        habitoRepository.deleteById(id);
    }
}
