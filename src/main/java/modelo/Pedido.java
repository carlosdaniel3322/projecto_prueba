package modelo;

import java.util.Date;

public class Pedido {

    private int id;
    private Date fecha;
    private String cliente;
    private String estado; 

    public Pedido() {}

    public Pedido(int id, Date fecha, String cliente, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.cliente = cliente;
        this.estado = estado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
