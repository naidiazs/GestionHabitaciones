// Nairobi Diaz - 2025114098
// Emmanuel Mercado - 2025114111
// Diego Ovalle - 2025114105

package gui;

import datos.Habitacion;
import javax.swing.JOptionPane;
import servicios.Registro;

public class Menu {
    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        
        // opciones del menu
        
        String men = "1. Ingresar habitacion \n2. Consultar habitacion \n3. Listar habitaciones \n4. Listar por numero de personas \n5. % habitaciones estrato 6 \n6. Promedio precio habitaciones con aire \n7. Habitacion mas barata \n8. Salir";
        int op = 0;
        Registro reg = new Registro(1000);
        
        // menu
        
        do {            
            try {
                op = Integer.parseInt(JOptionPane.showInputDialog(men));
                switch (op) {
                    case 1:
                        int codigo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de la habitacion"));
                        int numPersonas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de personas de la habitacion (de 1-3)"));
                        int estrato = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el estrato de la habitacion"));
                        boolean aire;
                        String yorn = JOptionPane.showInputDialog("Ingrese si la habitacion tiene o no aire (si / no)");
                        if(yorn.equals("si")){
                            aire = true;
                        }else if(yorn.equals("no")){
                            aire = false;
                        }else {
                            JOptionPane.showMessageDialog(null, "Opcion no valida ingrese (si / no)");
                            System.out.println("Error opcion no valida");
                            break;
                        }
                        Habitacion h = new Habitacion(codigo, numPersonas, estrato, aire);
                        reg.addHabitacion(h);
                        break;
                    case 2:
                        int code = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de la habitacion a buscar"));
                        JOptionPane.showMessageDialog(null, reg.buscar(code).toString());
                        break;
                    case 3:
                        JOptionPane.showMessageDialog(null, reg.toString());
                        break;
                    case 4:
                        int numP = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de personas a listar"));
                        JOptionPane.showMessageDialog(null, reg.listarNumPeronas(numP));
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(null, "El porcentaje de habitaciones estrato 6 es : " + reg.porcentajeEstratoSeis());
                        break;
                    case 6: 
                        JOptionPane.showMessageDialog(null, "El promedio de costos de habitaciones con aire es: " + Float.toString(reg.promedioConAire()));
                        break;
                    case 7:
                        JOptionPane.showMessageDialog(null, reg.menorPrecio().toString());
                        break;
                    case 8:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion no valida");
                        System.out.println("Error opcion no valida");
                }
            } catch (NumberFormatException x) {
                JOptionPane.showMessageDialog(null, "Dato mal digitados");
                System.out.println("Error al digitar un dato");
            }
        } while (op != 8);
        
    }
}
