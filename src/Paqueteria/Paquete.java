package Paqueteria;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Paquete {
    private String codigo;
    private String nombre;
    private LocalDate fechaSalida;
    private LocalDate fechaPrevista;
    private LocalDate fechaReal;

    public Paquete(String codigo, String nombre, LocalDate fechaSalida, LocalDate fechaPrevista, LocalDate fechaReal) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.fechaSalida = fechaSalida;
        this.fechaPrevista = fechaPrevista;
        this.fechaReal = fechaReal;

    }

    public String getEstado() {
        if (fechaSalida == null) {
            return "\nEstado --> En preparación";
        } else if (fechaReal == null){
            return "\nEstado --> En tránsito";
        } else {
            return "\nEstado --> Entregado";
        }
    }

    long getDiasEnRuta() {
        if (fechaReal == null) {
            return 0;
        } else {
            return ChronoUnit.DAYS.between(fechaSalida, fechaReal);
        }
    }

    long getDesviacionEntrega() {
        if (fechaReal == null) {
            return 0;
        } else {
            return ChronoUnit.DAYS.between(fechaPrevista, fechaReal);
        } //poner en el main si es resultado positivo: dias de retraso
        //si es negativo: dias de adelanto
    }

    boolean esEntregaFinDeSemana() {
        if (fechaReal == null) {
            return false;
        } else {
            return fechaReal.getDayOfWeek().getValue() == 6 || fechaReal.getDayOfWeek().getValue() == 7;
        }
    }





    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    public LocalDate getFechaPrevista() {
        return fechaPrevista;
    }
    public void setFechaPrevista(LocalDate fechaPrevista) {
        this.fechaPrevista = fechaPrevista;
    }
    public LocalDate getFechaReal() {
        return fechaReal;
    }

    public void setFechaReal(LocalDate fechaReal) {
        this.fechaReal = fechaReal;
    }

    public String toString() {
        return "===Paquete===\n" + "Codigo = " + codigo + " | Nombre = " + nombre + "\nFecha salida = " + fechaSalida +
                " | Fecha prevista = " + fechaPrevista + "\nFecha real = " + fechaReal;
    }


}
