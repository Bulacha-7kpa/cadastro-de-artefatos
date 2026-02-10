package com.ph.Grimorio.exceptions;

public class OperacaoNaoPermitidaException extends RuntimeException{

    public OperacaoNaoPermitidaException(){super("operação não permitida");}

    public OperacaoNaoPermitidaException(String message){super(message);}

}
