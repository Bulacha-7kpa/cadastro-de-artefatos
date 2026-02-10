package com.ph.Grimorio.dto;

import com.ph.Grimorio.domain.enums.NivelRisco;
import com.ph.Grimorio.domain.enums.TipoArtefato;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ArtefatoRequestDTO(

        Long id,

        @NotBlank(message = "Nome é obridatório")
        String nome,

        @Enumerated(EnumType.STRING)
        @NotNull(message = "Tipo é obrigatório")
        TipoArtefato tipoArtefato,

        @Min(1)
        @Max(5)
        @NotNull(message = "Nível de Risco é obrigatório")
        NivelRisco nivelRisco,


        @NotBlank(message = "Codigo Arcano é obrigatório")
        String codigoArcano,

        @NotNull(message = "Estado corrompido é obrigatório")
        boolean corrompido
) {}

