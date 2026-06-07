package estructuras;

import modelo.Tarea;
import tads.TADCola;

public class Cola implements TADCola {

    private NodoCola frente;
    private NodoCola fin;

    public Cola() {
        frente = null;
        fin = null;
    }

    @Override
    public boolean estaVacia() {
        return frente == null;
    }

    @Override
    public void encolar(Tarea tarea) {
        NodoCola nuevo = new NodoCola(tarea);

        if (estaVacia()) {
            frente = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
    }

    @Override
    public Tarea desencolar() {
        if (estaVacia()) return null;

        Tarea tarea = frente.tarea;
        frente = frente.siguiente;

        if (frente == null) fin = null;

        return tarea;
    }

    @Override
    public Tarea verFrente() {
        if (estaVacia()) return null;
        return frente.tarea;
    }

    // ===== PARA RECORRER LA COLA DESDE EL FORMULARIO =====
    public NodoCola getFrente() {
        return frente;
    }

    @Override
    public void listarEnConsola() {
        NodoCola aux = frente;
        System.out.println("=== COLA DE TAREAS ===");

        while (aux != null) {
            System.out.println(aux.tarea);
            aux = aux.siguiente;
        }
    }
}
