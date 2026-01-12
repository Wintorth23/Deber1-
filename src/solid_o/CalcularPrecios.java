/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_o;

/**
 *
 * @author jepeh
 */
public class CalcularPrecios {
    public double calcularPrecioFinal(double precio, IDescuento estrategiaDescuento) {
        return estrategiaDescuento.aplicar(precio);
    }
}
