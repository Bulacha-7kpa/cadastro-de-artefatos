package com.ph.Grimorio.exceptions;

public class CodigoArcanoDuplicadoException extends RuntimeException{

    public CodigoArcanoDuplicadoException(){super("Codigo Arcano duplicado");}

    public CodigoArcanoDuplicadoException(String message){super(message);}

}
