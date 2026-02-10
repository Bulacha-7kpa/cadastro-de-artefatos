package com.ph.Grimorio.controller;

import com.ph.Grimorio.domain.entity.Artefato;
import com.ph.Grimorio.dto.ArtefatoRequestDTO;
import com.ph.Grimorio.dto.ArtefatoResponseDTO;
import com.ph.Grimorio.service.ArtefatoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artefatos")
@AllArgsConstructor
public class ArtefatoController {

    // Injeção de dependência
    private final ArtefatoService artefatoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ArtefatoResponseDTO> criarArtefato(@RequestBody @Valid ArtefatoRequestDTO dto){
        ArtefatoResponseDTO response = artefatoService.salvarArtefato(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ArtefatoResponseDTO> listarArtefatos(){
        return artefatoService.listarTodosArtefatos();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Artefato buscarPorId(@PathVariable Long id){return artefatoService.buscarPorId(id);}

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<ArtefatoResponseDTO> atualizarArtefato(
            @PathVariable Long id,
            @RequestBody @Valid ArtefatoRequestDTO dto
    ){
        ArtefatoResponseDTO reponse = artefatoService.atualizarArtefato(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(reponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarArtefato(@PathVariable Long id){artefatoService.deletarArtefato(id);}
}
