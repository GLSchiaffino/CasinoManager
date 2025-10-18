package org.example;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Data
@SuperBuilder

public class Persona {
    private static double ID = 0;
    private String user;
    private String password;
    private Long tel;
    private Long fichas = 0L;
   /* @Builder.Default
    private List<Transaccion> transacciones= new ArrayList();
    private long cant_trans = transacciones.size();

    */

    public Transaccion crearTrans (Persona emisor, Persona receptor, Long monto, String tipo) {
        if (!(emisor instanceof Admin) && !(emisor instanceof Cajero)) {
            throw new IllegalArgumentException("Un usuario no hace Transacciones");
        }
        if (monto == null || monto <= 0) {
            throw new IllegalArgumentException("Por favor ingrese un valor positivo");
        }
        Transaccion transaccion;
        if ("DEPOSITO".equalsIgnoreCase(tipo)) {
            Deposito deposito = Deposito.builder()
                    .monto(monto)
                    .emisor(emisor)
                    .receptor(receptor)
                    .build();
            emisor.fichas-=monto; //resta las fichas al emisor
            receptor.fichas += monto;// suma las fichas al receptor
            System.out.println("SE HAN DEPOSITADO "+monto+" FICHAS\nDESDE EL USUARIO: "+ emisor.user+" AL USUARIO: "+receptor.user);
            transaccion = deposito; // establece q la transaccion es un deposito
        } else if ("RETIRO".equalsIgnoreCase(tipo)) {
            Retiro retiro = Retiro.builder()
                    .monto(monto)
                    .emisor(emisor)
                    .receptor(receptor)
                    .build();
            emisor.fichas += monto; //suma las fichas al emisor
            receptor.fichas-= monto;// resta las fichas al receptor
            System.out.println("SE HAN RETIRADO "+monto+" FICHAS\nDESDE EL USUARIO: "+ receptor.user+" AL USUARIO: "+emisor.user);
            transaccion = retiro; // establece q la transaccion es un deposito
        } else {
            throw new IllegalArgumentException("Tipo de transacción no válido");
        }

        return transaccion;
    }
}

