package com.gicavassini.gerenciador_pedidos.exception;

public class UserAlreadyExistsException extends  RuntimeException{
    public UserAlreadyExistsException() {
        super("Usuário já existe no sistema.");
    }
}
