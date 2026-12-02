package trabajoinstalación;

public class Instalacion {

    public static final double IVA = 0.21;
    public static int numeroInstalaciones = 0;
    
    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;
    
    public Instalacion(){
        numeroInstalaciones++;
    }
    
    //Getter.
    public String getNombre(){
        return nombre;
    }
    
    public String getTipo(){
        return tipo;
    }
    
    public double getPrecioHora(){
        return precioHora;
    }
    
    public boolean isDisponible(){
        return disponible;
    }
    
    //Setter.
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    
    public void setPrecioHora(double precioHora){
        if (precioHora >= 0) {
            this.precioHora = precioHora;
        } else {
            System.out.println("El precio debe ser positivo. El precio actual es: " + this.precioHora);
        }
    }
    
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }
    
   //Métodos. 
    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Precio/hora: " + precioHora);
        System.out.println("Disponibilidad: " + disponible);
    }
    
    public double calcularPrecio(int horas){
        double precio = precioHora * horas;
        return precio = precio * IVA;
    }
    
    public void camibarDisponibilidad(boolean disponible){
        this.disponible = disponible;
    }
    
    public static int getNumeroInstalaciones(){
        return numeroInstalaciones;
    }
    
}


