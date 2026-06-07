package tads;

import modelo.Tarea;

public interface TADCola {

    boolean estaVacia();

    void encolar(Tarea tarea);

    Tarea desencolar();

    Tarea verFrente();

    void listarEnConsola();

}
