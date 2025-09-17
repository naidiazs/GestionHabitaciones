// Nairobi Diaz - 2025114098
// Emmanuel Mercado - 2025114111
// Diego Ovalle - 2025114105

package datos;

public class Habitacion {
    
    // constructor 
    
    public Habitacion(int codigo, int numPersonas, int estrato, boolean aire) {
        
        this.codigo = codigo;
        this.numPersonas = numPersonas;
        this.estrato = estrato;
        this.aire = aire;
        
    }
    
    public Habitacion() {}
    
    // atributos
    
    private int codigo;
    private int numPersonas;
    private int estrato;
    private boolean aire;
    private int precio;
    
    // ------------------------------ //
    
    // metodos get y set
    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getNumPersonas() {
        return numPersonas;
    }

    public void setNumPersonas(int numPersonas) {
        this.numPersonas = numPersonas;
    }

    public int getEstrato() {
        return estrato;
    }

    public void setEstrato(int estrato) {
        this.estrato = estrato;
    }

    public boolean isAire() {
        return aire;
    }
    
    public void setAire(boolean aire) {
        this.aire = aire;
    }

    public int getPrecio() {
        return precio;
    }
    
    public void setPrecio(int precio) {
        this.precio = precio;
    }

    // metodo toString
    
    @Override
    public String toString() {
        return "Habitacion " + codigo + " - Capacidad: " + numPersonas + " personas - Estrato: " + estrato + " - Tiene aire: " + aire + " -  Precio: " + precio;
    }
    
    // ------------------------------ //

    // metodos precio
    
    private int precioPorNumPersonas() {
        switch(numPersonas) {
            case 1:
                return 70000;
            case 2:
                return 100000;            
            case 3:
                return 130000;
            default:
                System.out.println("Error en el numero de personas");
                return 0;
        }
    }
    
    private int precioAire() {
        return (isAire()) ? 20000 : 0;
    }
    
    private int incrementoEstrato() {
        return (estrato == 5 || estrato == 6) ? 30000 : 0;
    }
    
    public void calPrecio() {
        precio = precioPorNumPersonas() + precioAire() + incrementoEstrato();
    }
    
}
