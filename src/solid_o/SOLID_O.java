/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solid_o;

/**
 *
 * @author jepeh
 */
public class SOLID_O {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CalcularPrecios calc = new CalcularPrecios();
        
        double precioBase = 100.0;
        
        
        System.out.println("Regular: " + calc.calcularPrecioFinal(precioBase, new Descuento_Regular()));
        
       
        System.out.println("VIP: " + calc.calcularPrecioFinal(precioBase, new Descuento_vip()));
    }
    }
    

