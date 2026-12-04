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
        
        //Comprobar independencia.
        padel2.setNombre("Pista 2");
        padel2.setPrecioHora(15.0);
        padel2.setDisponible(false);
        
        System.out.println("Después de cambiar padel2: ");
        padel1.mostrarInformacion();
        padel2.mostrarInformacion();
        
        System.out.println("Instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
    }

}
