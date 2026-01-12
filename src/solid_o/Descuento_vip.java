/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solid_o;

/**
 *
 * @author jepeh
 */
public class Descuento_vip implements IDescuento{
    @Override
    public double aplicar(double precioOriginal) {
        return precioOriginal * 0.80; // 20% off
    }
    
}
