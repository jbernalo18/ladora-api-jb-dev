package com.ladora.ladora.api.exception;

public class HandleNotFound extends RuntimeException{
    public HandleNotFound(String mensaje){
        super(mensaje);
    }
}
