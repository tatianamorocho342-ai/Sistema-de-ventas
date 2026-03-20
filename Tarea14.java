/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea14;
import java.util .Scanner;
/**
 *
 * @author SUPER USUARIO
 */
public class Tarea14 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner leer = new Scanner(System.in);

        System.out.println("--- Sistema de Ventas ---");
        System.out.print("Ingrese el precio del producto: ");
        double precioOriginal = leer.nextDouble();

        System.out.print("Ingrese el porcentaje de descuento (ej. 15): ");
        double porcentaje = leer.nextDouble();
        double precioFinal = calcularDescuento(precioOriginal, porcentaje);
        System.out.println("El precio final con descuento es: $" + precioFinal);
    }
    public static double calcularDescuento(double precio, double descuento) {
        double ahorro = precio * (descuento / 100);
        double total = precio - ahorro;
        return total; 
    }
}
    
   
