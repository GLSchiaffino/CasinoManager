package org.example;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.SuperBuilder;

import javax.sql.rowset.JoinRowSet;
import java.sql.SQLOutput;

@Data
@SuperBuilder
public class Main {
    public static void main(String[] args) {
        // Probamos crear Personas con SuperBuilder

      Admin jordan =  Admin.builder()
              .user("Jordan10")
              .fichas(5000L)
              .password("12345a")
              .tel(2616828208L)
              .Status("Presidente")
              .build();
      Admin neron = Admin.builder()
              .user("Neron32.32")
              .password("Bokatomba323")
              .tel(2615066829L)
              .Status("Vicepresidente")
              .build();
      Admin paka = Admin.builder()
              .user("parquardt")
              .password("12345a")
              .tel(3518138821L)
              .Status("Encargado de cajeros")
              .build();

      Cliente cliente1 = Cliente.builder()
              .user("davidfvip")
              .password("12345a")
              .tel(5493865527522L)
              .categoria("oro")
              .promociones("bienvenida")
              .build();
        Cliente cliente2 = Cliente.builder()
                .user("rosavip3")
                .password("12345a")
                .tel(5493442472143L)
                .categoria("plata")
                .promociones("bienvenida")
                .build();
        Cliente cliente3 = Cliente.builder()
                .user("carmenvip")
                .password("12345a")
                .tel(+5493406432574L)
                .promociones("bienvenida")
                .build();
        Cajero sofi = Cajero.builder()
                .user("sofi")
                .fichas(0L)
                .password("12345a")
                .tel(5492617006705L)
                .build();
        Cajero juli = Cajero.builder()
                .user("juli")
                .fichas(0L)
                .password("12345a")
                .tel(5493515177666L)
                .build();
        Cajero roxy = Cajero.builder()
                .user("roxy")
                .password("12345a")
                .tel(5492613474135L)
                .build();

        // metodo ToString
     /* System.out.println(roxy);
      System.out.println(juli);
      System.out.println(sofi);
      System.out.println(paka);
      System.out.println(neron);
      System.out.println(jordan);
      System.out.println(cliente1);
      System.out.println(cliente2);
      System.out.println(cliente3);

      */
      jordan.crearTrans((Persona) jordan, (Persona) sofi,2000L,"DEPOSITO");
      System.out.println("\n");
      System.out.println(jordan);
      System.out.println(sofi);
      System.out.println("\n");
      jordan.crearTrans((Persona) jordan, (Persona) juli,2000L,"DEPOSITO");
      System.out.println("\n");
      System.out.println(jordan);
      System.out.println(juli);




    }
}