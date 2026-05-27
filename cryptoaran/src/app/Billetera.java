package app;

import controlador.ControladorMercado;
import modelo.Mercado;
import vista.VistaMercado;

public class Billetera {
    public static void main(String[] args) {
        Mercado modelo = new Mercado();
        VistaMercado vista = new VistaMercado();
        ControladorMercado controlador = new ControladorMercado(modelo, vista);
        
        vista.setVisible(true);
    }
}