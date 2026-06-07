package modelo;

public class Accion {

    private int idPedido;
    private String estadoAnterior;
    private String estadoNuevo;

    public Accion(int idPedido, String estadoAnterior, String estadoNuevo) {
        this.idPedido = idPedido;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getEstadoAnterior() {
        return estadoAnterior;
    }

    public String getEstadoNuevo() {
        return estadoNuevo;
    }

    @Override
    public String toString() {
        return "Pedido " + idPedido +
                " | Antes: " + estadoAnterior +
                " | Después: " + estadoNuevo;
    }
}
