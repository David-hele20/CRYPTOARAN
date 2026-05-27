package modelo; 

public class Criptomoneda {
    private String nombre;
    private double precioActual;
    private double precioAnterior;

    public Criptomoneda(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precioActual = precioInicial;
        this.precioAnterior = precioInicial;
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public double getPrecioActual() { 
        return precioActual; 
    }
    
    public double getPrecioAnterior() { 
        return precioAnterior; 
    }

    public void setPrecioActual(double nuevoPrecio) {
        this.precioAnterior = this.precioActual;
        this.precioActual = nuevoPrecio;
    }

    public String getTendencia() {
        if (precioActual > precioAnterior) return "▲ SUBIÓ";
        if (precioActual < precioAnterior) return "▼ BAJÓ";
        return "= ESTABLE";
    }
}