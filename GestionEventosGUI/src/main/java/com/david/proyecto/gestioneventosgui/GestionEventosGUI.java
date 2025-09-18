/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.david.proyecto.gestioneventosgui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
/**
 *
 * @author WILLIANS
 */
public class GestionEventosGUI extends JFrame{
 private JTable tablaEventos;
    private DefaultTableModel modeloTabla;
    private JSpinner spinnerFecha;
    private JSpinner spinnerHora;
    private JTextField txtDescripcion;
    
    public GestionEventosGUI() {
        // Configuración de la ventana principal
        setTitle("Gestor de Eventos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Crear componentes
        crearComponentes();
        
        // Organizar layout
        organizarLayout();
    }
    
    private void crearComponentes() {
        // Configurar modelo de tabla
        String[] columnas = {"Fecha", "Hora", "Descripción"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer que las celdas no sean editables
            }
        };
        
        // Crear tabla
        tablaEventos = new JTable(modeloTabla);
        tablaEventos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Configurar spinner de fecha
        spinnerFecha = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorFecha = new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy");
        spinnerFecha.setEditor(editorFecha);
        spinnerFecha.setValue(new Date()); // Fecha actual por defecto
        
        // Configurar spinner de hora
        spinnerHora = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editorHora = new JSpinner.DateEditor(spinnerHora, "HH:mm");
        spinnerHora.setEditor(editorHora);
        spinnerHora.setValue(new Date()); // Hora actual por defecto
        
        // Campo de descripción
        txtDescripcion = new JTextField(20);
        
        // Botones
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar seleccionado");
        JButton btnSalir = new JButton("Salir");
        
        // Agregar listeners a los botones
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarEvento();
            }
        });
        
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarEvento();
            }
        });
        
        btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salir();
            }
        });
        
        // Agregar componentes a paneles
        JPanel panelEntrada = new JPanel(new GridLayout(3, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Nuevo Evento"));
        panelEntrada.add(new JLabel("Fecha (dd/MM/yyyy):"));
        panelEntrada.add(spinnerFecha);
        panelEntrada.add(new JLabel("Hora (HH:mm):"));
        panelEntrada.add(spinnerHora);
        panelEntrada.add(new JLabel("Descripción:"));
        panelEntrada.add(txtDescripcion);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnSalir);
        
        // Agregar todo al frame principal
        getContentPane().setLayout(new BorderLayout(10, 10));
        getContentPane().add(panelEntrada, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(tablaEventos), BorderLayout.CENTER);
        getContentPane().add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void organizarLayout() {
        // El layout ya está organizado en crearComponentes()
        // Podemos agregar padding
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    private void agregarEvento() {
        // Validar descripción
        String descripcion = txtDescripcion.getText().trim();
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "La descripción no puede estar vacía", 
                "Validación", 
                JOptionPane.WARNING_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        
        // Obtener y formatear fecha
        Date fecha = (Date) spinnerFecha.getValue();
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        String fechaStr = formatoFecha.format(fecha);
        
        // Obtener y formatear hora
        Date hora = (Date) spinnerHora.getValue();
        SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
        String horaStr = formatoHora.format(hora);
        
        // Agregar fila a la tabla
        Object[] fila = {fechaStr, horaStr, descripcion};
        modeloTabla.addRow(fila);
        
        // Limpiar campo y dar foco
        txtDescripcion.setText("");
        txtDescripcion.requestFocus();
    }
    
    private void eliminarEvento() {
        int filaSeleccionada = tablaEventos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Selecciona un evento primero", 
                "Eliminar evento", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this, 
            "¿Eliminar el evento seleccionado?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            modeloTabla.removeRow(filaSeleccionada);
        }
    }
    
    private void salir() {
        dispose();
    }
    
    public static void main(String[] args) {
         // Ejecutar en el Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new GestionEventosGUI().setVisible(true);
            }
        });
    }
}
