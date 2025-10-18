package org.example;
import lombok.Data;
import lombok.experimental.SuperBuilder;
@Data
@SuperBuilder
public abstract class Transaccion {
    private static long ID_trans =0;
    private double monto;
    private Persona emisor;
    private Persona receptor;
    private Plataforma casino;
}
