/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ta_claseproducto;

/**
 *
 * @author luis
 */
public class TA_ClaseProducto {

   
    public static void main(String[] args) {
        // 1. Objeto 1 con datos válidos
        Producto p1 = new Producto("Laptop", 850.50, 10);
        System.out.println("=== Objeto 1 ===");
        p1.mostrarInformacion();

        // 2. Objeto 2 con datos válidos
        Producto p2 = new Producto("Mouse inalámbrico", 18.75, 45);
        System.out.println("=== Objeto 2 ===");
        p2.mostrarInformacion();

        // 3. Prueba con dato inválido en un setter
        System.out.println("=== Prueba de dato inválido ===");
        try {
            p1.setPrecio(-50.0); // Intentamos guardar un precio negativo
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado correctamente: " + e.getMessage());
        }

        // Comprobamos que el precio original de p1 no se dañó
        System.out.println("Precio actual de " + p1.getNombre() + ": $" + p1.getPrecio());
    }
}
