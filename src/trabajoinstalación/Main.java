package trabajoinstalación;

public class Main {

    public static void main(String[] args) {

        //Primera instalación (primer constructor).
        Instalacion padel1 = new Instalacion("Pista 1", "Pádel", 12.50);

        //Segunda instalación (segundo constructor).
        Instalacion tenis = new Instalacion("Pista Central", "Tenis", 10.00, false);

        //Tercera instalación (copia).
        Instalacion padel2 = new Instalacion(padel1);

        //Mostramos resultados.
        System.out.println("Datos Iniciales:");
        padel1.mostrarInformacion();
        padel2.mostrarInformacion();
        tenis.mostrarInformacion();
        
        //Precio negativo.
        padel.setPrecioHora(-15);
        System.out.println("Precio tras poner negativo: " + padel.getPrecioHora());
        System.out.println("Instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
    }

}
