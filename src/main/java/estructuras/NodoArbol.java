package estructuras;

import modelo.Pedido;

public class NodoArbol {

    public Pedido pedido;
    public NodoArbol izquierda;
    public NodoArbol derecha;

    public NodoArbol(Pedido pedido) {
        this.pedido = pedido;
        this.izquierda = null;
        this.derecha = null;
    }
}
