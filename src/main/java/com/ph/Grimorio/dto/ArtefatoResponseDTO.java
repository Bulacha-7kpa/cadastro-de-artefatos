package com.ph.Grimorio.dto;

import com.ph.Grimorio.domain.enums.NivelRisco;
import com.ph.Grimorio.domain.enums.TipoArtefato;

public record ArtefatoResponseDTO(

        Long id,

        String nome,

        TipoArtefato tipoArtefato,

        NivelRisco nivelRisco,

        String codigoArcano,

        boolean corrompido
) {}

