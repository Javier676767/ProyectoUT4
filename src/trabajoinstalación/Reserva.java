package trabajoinstalación;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    //Creamos todos los atributos.
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    //Hacemos el constructor.
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, LocalTime horaInicio, int duracion){
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public void setInstalacion(Instalacion instalacion) {
        this.instalacion = instalacion;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    
    public double calcularPrecio(){
        return instalacion.calcularPrecio(duracion);
    }
    
    public LocalTime getHoraFin(){
        return horaInicio.plusHours(duracion);
    }
    
    //Datos de la reserva.
    public void mostrarInformacion(){
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombreCliente);
        System.out.println("Instalación: " + instalacion.getNombre() + "(" + instalacion.getTipo() + ")");
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora inicio: " + horaInicio);
        System.out.println("Hora fin: " + getHoraFin());
        System.out.println("Duración: " + duracion + "h");
        System.out.println("Precio total: " + calcularPrecio() + "€");
    }
}
