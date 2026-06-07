package controladores;

import estructuras.ArbolABB;
import estructuras.ListaEnlazadaSimple;
import estructuras.NodoArbol;
import modelo.Pedido;
import persistencia.JSONPedidos;

public class PedidoController {

    private ListaEnlazadaSimple listaPedidos;  // Estructura secuencial
    private ArbolABB arbolPedidos;             // Árbol para búsquedas rápidas

    // CONSTRUCTOR
    public PedidoController() {
        listaPedidos = new ListaEnlazadaSimple();
        arbolPedidos = new ArbolABB();
        cargarPedidos();
    }

    // CARGAR PEDIDOS DESDE JSON A LA LISTA + ABB
    public void cargarPedidos() {
        listaPedidos = JSONPedidos.cargar();
        arbolPedidos = new ArbolABB();

        for (int i = 0; i < listaPedidos.size(); i++) {
            Pedido p = listaPedidos.get(i);
            arbolPedidos.insertar(p);  // Inserta ordenado por ID
        }
    }

    // AGREGAR NUEVO PEDIDO
    public void agregarPedido(Pedido p) {
        listaPedidos.insertarFinal(p);
        arbolPedidos.insertar(p);
        guardarCambios();
    }


    // BUSCAR POR ID USANDO EL ÁRBOL 
    public Pedido buscarPorId(int id) {
        return arbolPedidos.buscar(id);
    }


    // FILTRAR POR ESTADO USANDO INORDEN
    private void filtrarPorEstadoRec(NodoArbol nodo, String estado, ListaEnlazadaSimple resultado) {
        if (nodo != null) {
            filtrarPorEstadoRec(nodo.izquierda, estado, resultado);

            if (nodo.pedido.getEstado().equalsIgnoreCase(estado)) {
                resultado.insertarFinal(nodo.pedido);
            }

            filtrarPorEstadoRec(nodo.derecha, estado, resultado);
        }
    }

    public ListaEnlazadaSimple listarPorEstado(String estado) {
        ListaEnlazadaSimple resultado = new ListaEnlazadaSimple();
        filtrarPorEstadoRec(arbolPedidos.getRaiz(), estado, resultado);
        return resultado;
    }

    // FILTRAR POR CLIENTE USANDO INORDEN
    private void filtrarPorClienteRec(NodoArbol nodo, String cliente, ListaEnlazadaSimple resultado) {
        if (nodo != null) {
            filtrarPorClienteRec(nodo.izquierda, cliente, resultado);

            if (nodo.pedido.getCliente().equalsIgnoreCase(cliente)) {
                resultado.insertarFinal(nodo.pedido);
            }

            filtrarPorClienteRec(nodo.derecha, cliente, resultado);
        }
    }

    public ListaEnlazadaSimple listarPorCliente(String cliente) {
        ListaEnlazadaSimple resultado = new ListaEnlazadaSimple();
        filtrarPorClienteRec(arbolPedidos.getRaiz(), cliente, resultado);
        return resultado;
    }


    // LISTAR TODOS EN ORDEN (INORDEN DEL ABB)
    public ListaEnlazadaSimple listarTodos() {
        ListaEnlazadaSimple resultado = new ListaEnlazadaSimple();
        listarTodosRec(arbolPedidos.getRaiz(), resultado);
        return resultado;
    }

    private void listarTodosRec(NodoArbol nodo, ListaEnlazadaSimple resultado) {
        if (nodo != null) {
            listarTodosRec(nodo.izquierda, resultado);
            resultado.insertarFinal(nodo.pedido);
            listarTodosRec(nodo.derecha, resultado);
        }
    }

    // GUARDAR LISTA A JSON
    public void guardarCambios() {
        JSONPedidos.guardar(listaPedidos);
    }

    // GETTERS
    public ListaEnlazadaSimple getListaPedidos() {
        return listaPedidos;
    }

    public ArbolABB getArbolPedidos() {
        return arbolPedidos;
    }
}
