package uniquindio.edu.co.gimnasiouq.model;

import java.time.LocalDate;
import java.util.Date;

public class Membresia  {

    private TipoMembresia tipo;
    private double costo;
    private LocalDate fechaInicio;
    private LocalDate fechaVencimiento;
    private boolean estado; // true = activo, false = inactivo

    public Membresia() {
    }

    public Membresia(TipoMembresia tipo, double costo, LocalDate fechaInicio, LocalDate fechaVencimiento, boolean estado) {
        this.tipo = tipo;
        this.costo = costo;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
    }

    public TipoMembresia getTipo() {
        return tipo;
    }

    public void setTipo(TipoMembresia tipo) {
        this.tipo = tipo;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Membresia{" +
                "tipo=" + tipo +
                ", costo=" + costo +
                ", fechaInicio=" + fechaInicio +
                ", fechaVencimiento=" + fechaVencimiento +
                ", estado=" + estado +
                '}';
    }
}
