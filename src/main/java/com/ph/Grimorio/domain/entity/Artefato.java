package com.ph.Grimorio.domain.entity;

import com.ph.Grimorio.domain.enums.NivelRisco;
import com.ph.Grimorio.domain.enums.TipoArtefato;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_artefato")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Artefato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoArtefato tipoArtefato;

    @Enumerated(EnumType.STRING)
    private NivelRisco nivelRisco;

    private String codigoArcano;

    private boolean corrompido;
}
