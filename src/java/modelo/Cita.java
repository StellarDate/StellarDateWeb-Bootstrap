package modelo;

public class Cita {

    private int id;
    private String nombreCliente;
    private String servicio;
    private String fecha;

    public Cita() {
    }

    public Cita(String nombreCliente, String servicio, String fecha) {
        this.nombreCliente = nombreCliente;
        this.servicio = servicio;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}