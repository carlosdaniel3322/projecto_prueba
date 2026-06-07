package estructuras;

import modelo.Pedido;
import tads.TADArbolBusqueda;

public class ArbolABB implements TADArbolBusqueda {

    private NodoArbol raiz;

    @Override
    public void insertar(Pedido p) {
        raiz = insertarRec(raiz, p);
    }
    private NodoArbol insertarRec(NodoArbol nodo, Pedido p) {
        if (nodo == null) return new NodoArbol(p);
        if (p.getId() < nodo.pedido.getId())
            nodo.izquierda = insertarRec(nodo.izquierda, p);
        else
            nodo.derecha = insertarRec(nodo.derecha, p);
        return nodo;
    }
    @Override
    public Pedido buscar(int id) {
        return buscarRec(raiz, id);
    }
    private Pedido buscarRec(NodoArbol nodo, int id) {
        if (nodo == null) return null;
        if (id == nodo.pedido.getId()) return nodo.pedido;
        if (id < nodo.pedido.getId())
            return buscarRec(nodo.izquierda, id);
        else
            return buscarRec(nodo.derecha, id);
    }

    @Override
    public void inOrden() {
        inOrdenRec(raiz);
    }
    private void inOrdenRec(NodoArbol nodo) {
        if (nodo != null) {
            inOrdenRec(nodo.izquierda);
            System.out.println(nodo.pedido.getId() + " - " 
                               + nodo.pedido.getCliente() + " - " 
                               + nodo.pedido.getEstado());
            inOrdenRec(nodo.derecha);
        }
    }

    public NodoArbol getRaiz() {
        return raiz;
    }
}
