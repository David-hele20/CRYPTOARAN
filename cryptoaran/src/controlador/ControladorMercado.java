package controlador;

import modelo.Criptomoneda;
import modelo.Mercado;
import vista.VistaMercado;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import javax.swing.JOptionPane;

public class ControladorMercado implements ActionListener {
    private Mercado modelo;
    private VistaMercado vista;
    private Timer temporizador;

    public ControladorMercado(Mercado modelo, VistaMercado vista) {
        this.modelo = modelo;
        this.vista = vista;

        this.vista.btnCrear.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.chkSimulacionActiva.addActionListener(this);
        this.vista.radNormal.addActionListener(this);
        this.vista.radAlcista.addActionListener(this);
        this.vista.radBajista.addActionListener(this);

        this.temporizador = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent alertamercado) {
                modelo.simularFluctuacion(); 
                actualizarTablaEnVista();    
            }
        });

        actualizarTablaEnVista();
    }

    @Override
    public void actionPerformed(ActionEvent alertamercado) {
        if (alertamercado.getSource() == vista.btnCrear) {
            try {
                String nombre = vista.txtNombre.getText();
                double precio = Double.parseDouble(vista.txtPrecio.getText());
                
                modelo.agregarMoneda(nombre, precio);
                actualizarTablaEnVista();
                
                vista.txtNombre.setText("");
                vista.txtPrecio.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Ingresa un número válido para el precio.");
            }
        }

        if (alertamercado.getSource() == vista.btnEliminar) {
            int filaSeleccionada = vista.tablaMonedas.getSelectedRow();
            if (filaSeleccionada >= 0) {
                modelo.eliminarMoneda(filaSeleccionada);
                actualizarTablaEnVista();
            } else {
                JOptionPane.showMessageDialog(vista, "Selecciona una fila para eliminar.");
            }
        }

        if (alertamercado.getSource() == vista.chkSimulacionActiva) {
            if (vista.chkSimulacionActiva.isSelected()) {
                temporizador.start(); 
            } else {
                temporizador.stop();  
            }
        }

        if (alertamercado.getSource() == vista.radNormal)  modelo.setModoMercado(1);
        if (alertamercado.getSource() == vista.radAlcista) modelo.setModoMercado(2);
        if (alertamercado.getSource() == vista.radBajista) modelo.setModoMercado(3);
    }

    private void actualizarTablaEnVista() {
        vista.modeloTabla.setRowCount(0); 
        
        for (Criptomoneda crypto : modelo.getListaMonedas()) {
            Object[] fila = {
                crypto.getNombre(),
                crypto.getPrecioActual(),
                crypto.getPrecioAnterior(),
                crypto.getTendencia()
            };
            vista.modeloTabla.addRow(fila);
        }
    }
}