package tads;

import modelo.Pedido;

public interface TADArbolBusqueda {

    void insertar(Pedido pedido);   // insertar con clave ID
    Pedido buscar(int id);          // búsqueda por ID
    void inOrden();                 // recorrido ordenado
}