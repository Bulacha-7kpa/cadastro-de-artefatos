package com.ph.Grimorio.exceptions;

public class ArtefatoNaoEncontradoException extends RuntimeException{

    public ArtefatoNaoEncontradoException(){super("Artefato não encontrado");}

    public ArtefatoNaoEncontradoException(String message){super(message);}

}
