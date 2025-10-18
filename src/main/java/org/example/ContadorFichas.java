package org.example;
import lombok.Data;
import lombok.Builder;
@Data
@Builder
public class ContadorFichas {
    // fecha y hora de creacion
    private double fichas_actuales;
    private double cant_mov;
    private double cant_dep;
    private double cant_ret;

}
