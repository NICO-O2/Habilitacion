package co.edu.uniquindio.habilitacion.Module;

public class Inmueble {
    private String tipo;
    private String numHabitaciones;
    private String ciudad;
    private double valorArriendo;

    public Inmueble(String tipo, String numHabitaciones,String ciudad, double valorArriendo) {
        this.tipo = tipo;
        this.numHabitaciones = numHabitaciones;
        this.ciudad = ciudad;
        this.valorArriendo = valorArriendo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValorArriendo() {
        return valorArriendo;
    }

    public void setValorHarriendo(int valorHarriendo) {
        this.valorArriendo = valorHarriendo;
    }

    public String getNumHabitaciones() {
        return numHabitaciones;
    }

    public void setNumHabitaciones(String numHabitaciones) {
        this.numHabitaciones = numHabitaciones;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Inmueble{" +
                "tipo='" + tipo + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", numHabitaciones='" + numHabitaciones + '\'' +
                ", valorHarriendo=" +
                '}';
    }
}
