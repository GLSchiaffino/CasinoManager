package org.example;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
@Data
@SuperBuilder
@ToString(callSuper = true)
public class Cliente extends Persona{
    private String Nombre;
    private String Apellido;
    private String categoria;
    private String promociones;

}
