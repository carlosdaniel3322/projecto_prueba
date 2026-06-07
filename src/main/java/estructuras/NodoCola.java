package estructuras;

import modelo.Tarea;

public class NodoCola {
    public Tarea tarea;
    public NodoCola siguiente;

    public NodoCola(Tarea tarea) {
        this.tarea = tarea;
        this.siguiente = null;
    }
}
