package com.ph.Grimorio.service;

import com.ph.Grimorio.domain.entity.Artefato;
import com.ph.Grimorio.domain.enums.NivelRisco;
import com.ph.Grimorio.dto.ArtefatoRequestDTO;
import com.ph.Grimorio.dto.ArtefatoResponseDTO;
import com.ph.Grimorio.exceptions.ArtefatoNaoEncontradoException;
import com.ph.Grimorio.exceptions.CodigoArcanoDuplicadoException;
import com.ph.Grimorio.exceptions.OperacaoNaoPermitidaException;
import com.ph.Grimorio.repository.ArtefatoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ArtefatoService {

    // Injeção de dependência
    private final ArtefatoRepository artefatoRepository;

    // Métodos
    private ArtefatoResponseDTO toDTO(Artefato artefato) {
        return new ArtefatoResponseDTO(
                artefato.getId(),
                artefato.getNome(),
                artefato.getTipoArtefato(),
                artefato.getNivelRisco(),
                artefato.getCodigoArcano(),
                artefato.isCorrompido()
        );
    }

    private Artefato toEntity(ArtefatoRequestDTO dto) {
        return new Artefato(
                dto.id(),
                dto.nome(),
                dto.tipoArtefato(),
                dto.nivelRisco(),
                dto.codigoArcano(),
                dto.corrompido()
        );
    }

    public Artefato buscarPorId(Long id){
        return artefatoRepository.findById(id)
                .orElseThrow(ArtefatoNaoEncontradoException::new);
    }

    public List<ArtefatoResponseDTO> listarTodosArtefatos(){
        return artefatoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ArtefatoResponseDTO salvarArtefato(ArtefatoRequestDTO dto){

        Artefato artefato = toEntity(dto);

        boolean artefatoJaExiste = artefatoRepository.findByCodigoArcano(artefato.getCodigoArcano())
                .isPresent();

        if (artefatoJaExiste) {
            throw new CodigoArcanoDuplicadoException(dto.codigoArcano());
        }

        if (artefato.getNivelRisco().getNivel() >= NivelRisco.ALTO.getNivel() && !artefato.isCorrompido()) {
            throw new OperacaoNaoPermitidaException("Nivel de Risco alto, corrupção é obrigatória");
        }

        Artefato salvo = artefatoRepository.save(artefato);

        return toDTO(salvo);
    }

    public ArtefatoResponseDTO atualizarArtefato(Long id, ArtefatoRequestDTO dto){
        Artefato artefatoExistente = buscarPorId(id);

        Artefato artefatoNovo = toEntity(dto);

        boolean artefatoJaExiste = artefatoRepository.findByCodigoArcano(artefatoNovo.getCodigoArcano())
                .filter(a -> !a.getId().equals(id))
                .isPresent();

        if (artefatoJaExiste) {
            throw new CodigoArcanoDuplicadoException(dto.codigoArcano());
        }

        if (artefatoNovo.getNivelRisco().getNivel() >= NivelRisco.ALTO.getNivel() && !artefatoNovo.isCorrompido()) {
            throw new OperacaoNaoPermitidaException("Nivel de Risco alto, corrupção é obrigatória");
        }

        artefatoExistente.setNome(artefatoNovo.getNome());
        artefatoExistente.setCodigoArcano(artefatoNovo.getCodigoArcano());
        artefatoExistente.setCorrompido(artefatoNovo.isCorrompido());
        artefatoExistente.setTipoArtefato(artefatoNovo.getTipoArtefato());
        artefatoExistente.setNivelRisco(artefatoNovo.getNivelRisco());

        Artefato salvo = artefatoRepository.save(artefatoExistente);

        return toDTO(salvo);
    }

    public void deletarArtefato(Long id){
        Artefato artefato = buscarPorId(id);

        if (artefato.getNivelRisco().getNivel() >= NivelRisco.ALTO.getNivel()) {
            throw new OperacaoNaoPermitidaException("Esse artefato é muito poderoso para ser excluído.");
        }

        artefatoRepository.delete(artefato);
    }
}
