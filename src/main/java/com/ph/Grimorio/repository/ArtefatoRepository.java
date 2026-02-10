package com.ph.Grimorio.repository;

import com.ph.Grimorio.domain.entity.Artefato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArtefatoRepository extends JpaRepository<Artefato, Long> {

    Optional<Artefato> findByCodigoArcano(String codigoArcano);
}
