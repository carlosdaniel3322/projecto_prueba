package estructuras;

import modelo.Pedido;
import tads.TADListaEnlazadaSimple;

public class ListaEnlazadaSimple implements TADListaEnlazadaSimple {

    private NodoSimple cabeza;
    private int tamaño;

    public ListaEnlazadaSimple() {
        cabeza = null;
        tamaño = 0;
    }

    @Override
    public void insertarFinal(Pedido pedido) {
        NodoSimple nuevo = new NodoSimple(pedido);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoSimple aux = cabeza;
            while (aux.siguiente != null) {
                aux = aux.siguiente;
            }
            aux.siguiente = nuevo;
        }

        tamaño++;
    }

    @Override
    public Pedido get(int index) {
        if (index < 0 || index >= tamaño)
            return null;

        NodoSimple aux = cabeza;
        int contador = 0;

        while (aux != null) {
            if (contador == index)
                return aux.pedido;
            aux = aux.siguiente;
            contador++;
        }

        return null;
    }

    @Override
    public int size() {
        return tamaño;
    }

    public NodoSimple getCabeza() {
        return cabeza;
    }
}
