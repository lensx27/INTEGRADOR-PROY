package com.utp.integrador.repositories;

import com.utp.integrador.models.Habito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitoRepository extends JpaRepository<Habito, Long> {
    long countByUsuario_IdUsuario(Long idUsuario);
}
