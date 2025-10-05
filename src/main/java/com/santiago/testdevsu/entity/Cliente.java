package com.santiago.testdevsu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@PrimaryKeyJoinColumn(name = "clienteId")
public class Cliente extends Persona {
    private String contrasena;
    private boolean estado;
}
