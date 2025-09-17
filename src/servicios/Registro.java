// Nairobi Diaz - 2025114098
// Emmanuel Mercado - 2025114111
// Diego Ovalle - 2025114105

package servicios;

import datos.Habitacion;

public class Registro {
    
    // vector

    private Habitacion habitaciones[];
    private int numH = 0;
    
    // constructor 
    
    public Registro(int num) {
        habitaciones= new Habitacion[num];
    }
    
    // ------------------------------ //
    
    // metodos
    
    // ingresar habitacion
    
    public void addHabitacion(Habitacion x) {
        habitaciones[numH++] = x;
        habitaciones[numH - 1].calPrecio();
    }
    
    // buscar habitacion dado un codigo
    
    public Habitacion buscar(int codigo) {
        for(int i = 0; i < numH; i++) {
            if(habitaciones[i].getCodigo() == codigo){
                return habitaciones[i];
            }
        }
        System.out.println("Error habitacion no encontrada");
        return new Habitacion();
    }
    
    // listar habitaciones 

    @Override
    public String toString() {
        String lis =  "";
        for (int i = 0; i < numH; i++) {
            lis += habitaciones[i].toString() + "\n";
        }
        if(lis.equals("")){
            System.out.println("Error no hay habitaciones registradas");
            return "No hay habitaciones registradas para listar";
        }
        return lis;
    }
    
    // listar por numero de personas
    
    public String listarNumPeronas(int num) {
        String lis = "";
        for (int i = 0; i < numH; i++) {
            if(habitaciones[i].getNumPersonas() == num) {
                lis += habitaciones[i].toString() + "\n";
            }
        }
        if(lis.equals("")){
            System.out.println("Error no hay habitaciones con ese numero de personas");
            return "No hay habitaciones con ese numero de personas";
        }
        return lis;
    }
    
    // % habitaciones estrato 6
    
    public String porcentajeEstratoSeis() {
        int num = 0;
        float por;
        for (int i = 0; i < numH; i++) {
            if(habitaciones[i].getEstrato() == 6) num++;
        }
        if(numH == 0) {
            System.out.println("Error no hay habitaciones registradas");
            return "0%";
        }
        por = num * 100 / numH;
        return Float.toString(por) + "%";
    }
    
    // promedio costo habitaciones con aire
    
    public float promedioConAire() {
        int sum = 0;
        int c = 0;
        float prom;
        for (int i = 0; i < numH; i++) {
            if(habitaciones[i].isAire()) {
                sum += habitaciones[i].getPrecio();
                c++;
            }
        }
        if(c == 0) {
            System.out.println("Error no hay habitaciones con aire");
            return 0;
        }
        prom = sum / c;
        return prom;
    }
    
    // habitacion de menor precio
    
    public Habitacion menorPrecio() {
        Habitacion menor = habitaciones[0];
        for (int i = 1; i < numH; i++) {
            if(habitaciones[i].getPrecio() < menor.getPrecio()) menor = habitaciones[i];
        }
        return menor;
    }
    
}
