package com.gicavassini.gerenciador_pedidos.exception;

public class InvalidCredentialException extends RuntimeException {
    public InvalidCredentialException() {
        super("Usuário ou senha inválidos.");
    }
}
