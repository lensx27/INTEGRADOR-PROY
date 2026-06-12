package com.utp.integrador.dto;

import com.utp.integrador.models.Usuario;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioProgreso {

    private Usuario usuario;
    private long totalTareas;
    private long tareasCompletadas;
    private long totalHabitos;
    private int porcentaje;
}
