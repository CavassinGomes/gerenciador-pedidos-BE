package com.gicavassini.gerenciador_pedidos.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String resourceName) {
        super(resourceName + " não encontrado(a).");
    }
}
