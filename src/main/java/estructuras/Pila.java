package estructuras;

import tads.TADPila;

public class Pila implements TADPila {

    private NodoPila tope;

    public Pila() {
        tope = null;
    }

    @Override
    public void apilar(Object dato) {
        NodoPila nuevo = new NodoPila(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    @Override
    public Object desapilar() {
        if (tope == null) return null;
        Object dato = tope.dato;
        tope = tope.siguiente;
        return dato;
    }

    @Override
    public boolean estaVacia() {
        return tope == null;
    }

    public NodoPila getTopeNodo() {
        return tope;
    }
}
