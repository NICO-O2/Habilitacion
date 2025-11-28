package co.edu.uniquindio.habilitacion.Module;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alquiler {
    private Cliente cliente;
    private Inmueble inmueble;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double precioMes;
    private double precioTotal;
    private int tiempo;


    public Alquiler(Cliente cliente, Inmueble inmueble,  LocalDate fechaInicio, LocalDate fechaFin) {
        this.cliente = cliente;
        this.inmueble = inmueble;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioMes = inmueble.getValorArriendo();
        long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        this.tiempo = (int)(dias/30);
        this.precioTotal = this.precioMes * this.tiempo;


    }

    public void setTiempo() {
        long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        this.tiempo = (int)(dias/30);
        this.precioTotal = this.precioMes * this.tiempo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Inmueble getInmueble() {
        return inmueble;
    }

    public void setInmueble(Inmueble inmueble) {
        this.inmueble = inmueble;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public double getPrecioMes() {
        return precioMes;
    }

    public void setPrecioMes(double precioMes) {
        this.precioMes = precioMes;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public int getTiempo() {
        return tiempo;
    }

    @Override
    public String toString() {
        return "Alquiler{" +
                "cliente=" + cliente +
                ", inmueble=" + inmueble +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", precioMes=" + precioMes +
                ", precioTotal=" + precioTotal +
                '}';
    }
}
