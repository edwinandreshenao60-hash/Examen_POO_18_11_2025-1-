package Ejercicios_POO.Examen_Practico_Foodie_Delivery;

public class Bebida extends ItemMenu {
    // Atributo adicional privado (encapsulamiento)
    private int volumenML;
    
    // Constructor de la clase hija
    public Bebida(String id, String nombre, double precio, int volumenML) {
        // Llamo al constructor del PADRE con super()
        super(id, nombre, precio);
        // Inicializo el atributo propio de esta clase
        this.volumenML = volumenML;
    }
    
    // Método get para el atributo adicional
    public int getVolumenML() {
        return volumenML;
    }
    
    // Método set para el atributo adicional
    public void setVolumenML(int volumenML) {
        this.volumenML = volumenML;
    }
    
    // sobreescribo del método obtenerDetalles() - polimorfismo
    @Override
    public String obtenerDetalles() {
        // Llamo al método del padre con super
        String detallesPadre = super.obtenerDetalles();
        
        // Agrego la información adicional del volumen
        return detallesPadre + " | Volumen: " + volumenML + " ml";
    }
}