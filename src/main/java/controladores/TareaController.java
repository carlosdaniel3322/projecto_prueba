package controladores;

import estructuras.Cola;
import estructuras.NodoCola;
import modelo.Tarea;
import persistencia.JSONTareas;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TareaController {

    private Cola colaTareas;
    private int contador;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public TareaController() {
        colaTareas = JSONTareas.cargarTareas();
        contador = obtenerUltimoId();
    }

    private int obtenerUltimoId() {
        int max = 0;
        NodoCola actual = colaTareas.getFrente();

        while (actual != null) {
            if (actual.tarea.getIdTarea() > max)
                max = actual.tarea.getIdTarea();

            actual = actual.siguiente;
        }

        return max;
    }

    public void generarTarea(int idPedido, String descripcion) {

        contador++;

        Tarea t = new Tarea(
                contador,
                idPedido,
                descripcion,
                new Date(),   // Fecha actual
                "Pendiente"
        );

        colaTareas.encolar(t);
        JSONTareas.guardarTareas(colaTareas);
    }

    public Tarea procesar() {
        Tarea t = colaTareas.desencolar();
        JSONTareas.guardarTareas(colaTareas);
        return t;
    }

    public Cola getCola() {
        return colaTareas;
    }
}
