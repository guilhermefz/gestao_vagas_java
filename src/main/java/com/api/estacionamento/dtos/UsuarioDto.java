package com.api.estacionamento.dtos;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class UsuarioDto {

    private UUID Id;
    @NotNull
    private String Nome;
    @NotNull
    private String Cpf;
    private String Telefone;
}
