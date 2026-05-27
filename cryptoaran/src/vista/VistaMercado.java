package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VistaMercado extends JFrame {
    public JLabel lblNombre = new JLabel("Nombre Crypto:");
    public JLabel lblPrecio = new JLabel("Precio Inicial:");
    public JTextField txtNombre = new JTextField(10);
    public JTextField txtPrecio = new JTextField(10);

    public JButton btnCrear = new JButton("Crear");
    public JButton btnEliminar = new JButton("Eliminar");

    public JCheckBox chkSimulacionActiva = new JCheckBox("Activar Simulación en Vivo");
    public JRadioButton radNormal = new JRadioButton("Mercado Normal", true);
    public JRadioButton radAlcista = new JRadioButton("Mercado Alcista");
    public JRadioButton radBajista = new JRadioButton("Mercado Bajista");
    public ButtonGroup grupoRadio = new ButtonGroup();

    public JTable tablaMonedas = new JTable();
    public DefaultTableModel modeloTabla = new DefaultTableModel();
    public JScrollPane scrollTabla;

    public VistaMercado() {
        setTitle("Panel de Control - Mercado Cryptoaran");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); 

        grupoRadio.add(radNormal);
        grupoRadio.add(radAlcista);
        grupoRadio.add(radBajista);

        lblNombre.setBounds(20, 20, 100, 25); add(lblNombre);
        txtNombre.setBounds(130, 20, 120, 25); add(txtNombre);
        
        lblPrecio.setBounds(270, 20, 100, 25); add(lblPrecio);
        txtPrecio.setBounds(370, 20, 120, 25); add(txtPrecio);

        chkSimulacionActiva.setBounds(20, 60, 220, 25); add(chkSimulacionActiva);
        
        radNormal.setBounds(250, 60, 120, 25); add(radNormal);
        radAlcista.setBounds(370, 60, 120, 25); add(radAlcista);
        radBajista.setBounds(490, 60, 120, 25); add(radBajista);

        btnCrear.setBounds(150, 100, 130, 30); add(btnCrear);
        btnEliminar.setBounds(310, 100, 130, 30); add(btnEliminar);

        modeloTabla.addColumn("Moneda / Siglas");
        modeloTabla.addColumn("Precio Actual ($)");
        modeloTabla.addColumn("Precio Anterior ($)");
        modeloTabla.addColumn("Tendencia");
        tablaMonedas.setModel(modeloTabla);
        
        scrollTabla = new JScrollPane(tablaMonedas);
        scrollTabla.setBounds(20, 150, 540, 280);
        add(scrollTabla);
    }
}