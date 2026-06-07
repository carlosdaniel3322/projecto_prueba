package tads;
import modelo.Pedido;

public interface TADListaEnlazadaSimple {

    void insertarFinal(Pedido pedido);
    Pedido get(int index);
    int size();
}
