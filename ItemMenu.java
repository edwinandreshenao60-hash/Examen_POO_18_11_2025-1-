package Ejercicios_POO.Examen_Practico_Foodie_Delivery;

public class ItemMenu {
    // Atributos privados (encapsulamiento)
    private String id;
    private String nombre;
    private double precio;
    
    // Constructor: inicializo los tres atributos
    public ItemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }
    
    // Métodos get (para obtener/leer los valores)
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    // Métodos set (para modificar los valores)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Método que será SOBRESCRITO en las clases hijas (polimorfismo)
    public String obtenerDetalles() {
        return "ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio;
    }
}