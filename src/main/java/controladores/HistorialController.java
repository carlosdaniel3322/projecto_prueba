package controladores;

import estructuras.Pila;
import modelo.Accion;

public class HistorialController {

    private Pila pila;

    public HistorialController() {
        pila = new Pila();
    }

    public void registrarCambio(int idPedido, String anterior, String nuevo) {
        Accion a = new Accion(idPedido, anterior, nuevo);
        pila.apilar(a);
    }

    public Accion deshacer() {
        Object resultado = pila.desapilar();
        if (resultado instanceof Accion) {
            return (Accion) resultado;
        }
        return null;
    }

    public boolean hayAcciones() {
        return !pila.estaVacia();
    }

    public Pila getPila() {
        return pila;
    }
}
