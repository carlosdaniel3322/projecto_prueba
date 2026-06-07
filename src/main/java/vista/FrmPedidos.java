package vista;

import controladores.PedidoController;
import controladores.TareaController;
import controladores.HistorialController;
import estructuras.ListaEnlazadaSimple;
import estructuras.NodoSimple;
import modelo.Pedido;
import modelo.Accion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FrmPedidos extends JFrame {

    private PedidoController controller;
    private TareaController tareaController;
    private HistorialController historial = new HistorialController();

    private JTextField txtId, txtCliente;
    private JComboBox<String> cbEstado;
    private JTable tabla;
    
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public FrmPedidos() {

        controller = new PedidoController();
        tareaController = new TareaController();

        setTitle("Gestión de Pedidos");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // PANEL SUPERIOR
        JPanel panelTop = new JPanel(new GridLayout(1, 3, 10, 10));

        txtId = new JTextField();
        txtCliente = new JTextField();

        JPanel panelId = new JPanel(new BorderLayout(5, 5));
        panelId.add(new JLabel("ID Pedido"), BorderLayout.NORTH);
        panelId.add(txtId, BorderLayout.CENTER);

        JPanel panelCliente = new JPanel(new BorderLayout(5, 5));
        panelCliente.add(new JLabel("Cliente"), BorderLayout.NORTH);
        panelCliente.add(txtCliente, BorderLayout.CENTER);

        cbEstado = new JComboBox<>(new String[]{
                "pendiente", "en preparación", "enviado", "completado"
        });

        JPanel panelEstado = new JPanel(new BorderLayout(5, 5));
        panelEstado.add(new JLabel("Estado"), BorderLayout.NORTH);
        panelEstado.add(cbEstado, BorderLayout.CENTER);

        panelTop.add(panelId);
        panelTop.add(panelCliente);
        panelTop.add(panelEstado);

        add(panelTop, BorderLayout.NORTH);

        // TABLA
        tabla = new JTable();
        tabla.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new GridLayout(2, 4, 10, 10));

        JButton btnRegistrar = new JButton("Registrar Pedido");
        JButton btnBuscar = new JButton("Buscar por ID");
        JButton btnFiltrarCliente = new JButton("Filtrar por Cliente");
        JButton btnFiltrarEstado = new JButton("Filtrar por Estado");
        JButton btnListar = new JButton("Listar Todo");
        JButton btnGuardarEstado = new JButton("Guardar Estado");
        JButton btnDeshacer = new JButton("Deshacer Cambio");
        JButton btnHistorial = new JButton("Ver Historial");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnFiltrarCliente);
        panelBotones.add(btnFiltrarEstado);
        panelBotones.add(btnListar);
        panelBotones.add(btnGuardarEstado);
        panelBotones.add(btnDeshacer);
        panelBotones.add(btnHistorial);

        add(panelBotones, BorderLayout.SOUTH);

        // EVENTOS
        btnRegistrar.addActionListener(e -> registrar());
        btnBuscar.addActionListener(e -> buscar());
        btnFiltrarCliente.addActionListener(e -> filtrarCliente());
        btnFiltrarEstado.addActionListener(e -> filtrarEstado());
        btnListar.addActionListener(e -> listarTodo());
        btnGuardarEstado.addActionListener(e -> guardarEstado());
        btnDeshacer.addActionListener(e -> deshacerCambio());
        btnHistorial.addActionListener(e -> new FrmHistorial(historial).setVisible(true));
    }

    private void registrar() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String cliente = txtCliente.getText();
            String estado = cbEstado.getSelectedItem().toString();

            Pedido existente = controller.buscarPorId(id);

            if (existente != null) {
                JOptionPane.showMessageDialog(this, "El ID ya existe.");
                txtId.setText("");
                txtId.requestFocus();
                return;
            }

            Pedido p = new Pedido(id, new Date(), cliente, estado);
            controller.agregarPedido(p);

            tareaController.generarTarea(id, "Procesar pedido de " + cliente);

            JOptionPane.showMessageDialog(this, "Pedido registrado y tarea creada.");

            txtId.setText("");
            txtCliente.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Datos incorrectos.");
        }
    }

    private void guardarEstado() {
        try {
            int id = Integer.parseInt(txtId.getText());
            Pedido p = controller.buscarPorId(id);

            if (p == null) {
                JOptionPane.showMessageDialog(this, "Pedido no válido.");
                return;
            }

            String anterior = p.getEstado();
            String nuevo = cbEstado.getSelectedItem().toString();

            historial.registrarCambio(id, anterior, nuevo);

            p.setEstado(nuevo);
            controller.guardarCambios();

            JOptionPane.showMessageDialog(this, "Estado actualizado.");
            listarTodo();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar.");
        }
    }

    private void deshacerCambio() {
        if (!historial.hayAcciones()) {
            JOptionPane.showMessageDialog(this, "No hay acciones para deshacer.");
            return;
        }

        Accion accion = historial.deshacer();

        Pedido p = controller.buscarPorId(accion.getIdPedido());
        if (p == null) {
            JOptionPane.showMessageDialog(this, "El pedido ya no existe.");
            return;
        }

        p.setEstado(accion.getEstadoAnterior());
        controller.guardarCambios();

        JOptionPane.showMessageDialog(this, "Cambio revertido.");
        listarTodo();
    }

    private void buscar() {
        try {
            int id = Integer.parseInt(JOptionPane.showInputDialog("ID a buscar:"));
            Pedido p = controller.buscarPorId(id);

            if (p == null) {
                JOptionPane.showMessageDialog(this, "No encontrado.");
                return;
            }

            txtId.setText(String.valueOf(p.getId()));
            txtCliente.setText(p.getCliente());
            cbEstado.setSelectedItem(p.getEstado());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "ID inválido.");
        }
    }

    private void filtrarCliente() {
        String cliente = JOptionPane.showInputDialog("Cliente:");
        if (cliente != null) actualizarTabla(controller.listarPorCliente(cliente));
    }

    private void filtrarEstado() {
        actualizarTabla(controller.listarPorEstado(cbEstado.getSelectedItem().toString()));
    }

    private void listarTodo() {
        actualizarTabla(controller.listarTodos());
    }

    private void actualizarTabla(ListaEnlazadaSimple lista) {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Fecha", "Cliente", "Estado"}, 0
        );

        NodoSimple aux = lista.getCabeza();
        while (aux != null) {
            Pedido p = aux.pedido;

            model.addRow(new Object[]{
                    p.getId(),
                    sdf.format(p.getFecha()),
                    p.getCliente(),
                    p.getEstado()
            });

            aux = aux.siguiente;
        }

        tabla.setModel(model);
    }
}
