package vista;

import controladores.HistorialController;
import estructuras.NodoPila;
import modelo.Accion;

import javax.swing.*;
import java.awt.*;

public class FrmHistorial extends JFrame {

    private HistorialController historial;

    public FrmHistorial(HistorialController historial) {
        this.historial = historial;

        setTitle("Historial de Cambios");
        setSize(500, 400);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        add(scroll, BorderLayout.CENTER);

        NodoPila aux = historial.getPila().getTopeNodo();

        while (aux != null) {
            Accion a = (Accion) aux.dato;
            area.append(a.toString() + "\n");
            aux = aux.siguiente;
        }
    }
}
