package org.example;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
@SuperBuilder
@Data
@ToString(callSuper = true)
public class Cajero extends Persona {
    private ContadorFichas contadorFichas;
}
