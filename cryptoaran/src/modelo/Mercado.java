package modelo;

import java.util.ArrayList;
import java.util.Random;

public class Mercado {
    private ArrayList<Criptomoneda> listaMonedas;
    private Random aleatorio;
    private int modoMercado; 

    public Mercado() {
        this.listaMonedas = new ArrayList<>();
        this.aleatorio = new Random();
        this.modoMercado = 1; 
        
        listaMonedas.add(new Criptomoneda("Bitcoin (BTC)", 62000.0));
        listaMonedas.add(new Criptomoneda("Ethereum (ETH)", 3100.0));
        listaMonedas.add(new Criptomoneda("Solana (SOL)", 145.0));
    }

    public void agregarMoneda(String nombre, double precioInicial) {
        listaMonedas.add(new Criptomoneda(nombre, precioInicial));
    }

    public void eliminarMoneda(int indice) {
        if (indice >= 0 && indice < listaMonedas.size()) {
            listaMonedas.remove(indice);
        }
    }

    public ArrayList<Criptomoneda> getListaMonedas() { 
        return listaMonedas; 
    }
    
    public void setModoMercado(int modo) { 
        this.modoMercado = modo; 
    }

    public void simularFluctuacion() {
        for (Criptomoneda crypto : listaMonedas) {
            double precio = crypto.getPrecioActual();
            double porcentaje = (aleatorio.nextDouble() * 10) - 5; 
            
            if (modoMercado == 2) porcentaje += 3; 
            if (modoMercado == 3) porcentaje -= 3; 

            double nuevoPrecio = precio + (precio * (porcentaje / 100));
            nuevoPrecio = Math.round(nuevoPrecio * 100.0) / 100.0; 
            
            if (nuevoPrecio < 0.01) nuevoPrecio = 0.01; 
            crypto.setPrecioActual(nuevoPrecio);
        }
    }
}