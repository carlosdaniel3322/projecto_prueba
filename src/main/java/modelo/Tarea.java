package modelo;

import java.util.Date;

public class Tarea {

    private int idTarea;
    private int idPedido;
    private String descripcion;
    private Date fecha;
    private String estado;

    public Tarea(int idTarea, int idPedido, String descripcion, Date fecha, String estado) {
        this.idTarea = idTarea;
        this.idPedido = idPedido;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
    }

    public int getIdTarea() { return idTarea; }
    public int getIdPedido() { return idPedido; }
    public String getDescripcion() { return descripcion; }
    public Date getFecha() { return fecha; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
