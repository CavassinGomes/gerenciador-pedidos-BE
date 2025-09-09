package com.gicavassini.gerenciador_pedidos.dto;

import com.gicavassini.gerenciador_pedidos.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String userName;
    private Set<Role> roles;
}
