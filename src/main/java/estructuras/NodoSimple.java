package estructuras;

import modelo.Pedido;

public class NodoSimple {

    public Pedido pedido;
    public NodoSimple siguiente;

    public NodoSimple(Pedido pedido) {
        this.pedido = pedido;
        this.siguiente = null;
    }
}
