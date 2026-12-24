/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ta_claseproducto;

public class Producto {
    // Atributos privados (encapsulamiento)
    private String nombre;
    private double precio;
    private int stock;

    // Constructor con parámetros (usa los setters para validar)
    public Producto(String nombre, double precio, int stock) {
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
    }
}
