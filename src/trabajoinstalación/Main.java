package trabajoinstalación;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {

        //Primera instalación (primer constructor).
        Instalacion padel1 = new Instalacion("Pista 1", "Pádel", 12.50);

        //Segunda instalación (segundo constructor).
        Instalacion tenis = new Instalacion("Pista Central", "Tenis", 10.00, false);

        //Tercera instalación (copia).
        Instalacion padel2 = new Instalacion(padel1);

        //Reservas para probar.
        Reserva reserva1 = new Reserva("R001", "Roberto Villafranca", tenis, LocalDate.of(2026, 9, 12), LocalTime.of(17, 0), 2);
        Reserva reserva2 = new Reserva("R002", "Javier Villarejo", padel1, LocalDate.of(2026, 10, 12), LocalTime.of(16, 0), 3);
        
        //Mostramos la descripción de las reservas.
        System.out.println(reserva1.generarDescripcion());
        System.out.println("----------------------------------\n");
        System.out.println(reserva2.generarDescripcion());
        System.out.println("----------------------------------\n");

    }

}
