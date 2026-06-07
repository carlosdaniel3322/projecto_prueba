package vista;

import controladores.TareaController;
import estructuras.NodoCola;
import modelo.Tarea;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;

public class FrmTareas extends JFrame {

    private TareaController controller;
    private JTable tabla;
    private DefaultTableModel modelo;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public FrmTareas() {

        controller = new TareaController();

        setTitle("Gestión de Tareas (Cola FIFO)");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        modelo = new DefaultTableModel(
                new Object[]{"ID Tarea", "ID Pedido", "Descripción", "Fecha", "Estado"}, 0
        );

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // BOTONES
        JButton btnProcesar = new JButton("Procesar siguiente tarea");
        btnProcesar.addActionListener(e -> procesarTarea());

        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarTabla());

        JPanel panel = new JPanel();
        panel.add(btnProcesar);
        panel.add(btnRefrescar);

        add(panel, BorderLayout.SOUTH);

        cargarTabla();
    }

    // ============================
    // CARGAR DATOS EN TABLA
    // ============================
    private void cargarTabla() {

        modelo.setRowCount(0);

        NodoCola actual = controller.getCola().getFrente();

        while (actual != null) {

            Tarea t = actual.tarea;

            modelo.addRow(new Object[]{
                    t.getIdTarea(),
                    t.getIdPedido(),
                    t.getDescripcion(),
                    sdf.format(t.getFecha()), // FORMATO DE FECHA
                    t.getEstado()
            });

            actual = actual.siguiente;
        }
    }

    // ============================
    // PROCESAR TAREA (DESENCOLAR)
    // ============================
    private void procesarTarea() {

        Tarea t = controller.procesar();

        if (t == null) {
            JOptionPane.showMessageDialog(this, "No hay tareas en la cola.");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Tarea procesada:\n" +
                "ID: " + t.getIdTarea() + "\n" +
                "Descripción: " + t.getDescripcion()
        );

        cargarTabla();
    }
}
