package Ejercicios_POO.Examen_Practico_Foodie_Delivery;

public class PlatoComida extends ItemMenu {
    // Atributo adicional privado (encapsulamiento)
    private boolean esVegetariano;
    
    // este es el Constructor de la clase hija
    public PlatoComida(String id, String nombre, double precio, boolean esVegetariano) {
        // Llamo al constructor del PADRE con super()
        super(id, nombre, precio);
        // Inicializo el atributo propio de esta clase
        this.esVegetariano = esVegetariano;
    }
    
    // Método get para el atributo adicional
    public boolean getEsVegetariano() {
        return esVegetariano;
    }
    
    // Método set para el atributo adicional
    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }
    
    // sobreescribo del método obtenerDetalles() - polimorfismo
    @Override
    public String obtenerDetalles() {
        // Llamo al método del padre con super
        String detallesPadre = super.obtenerDetalles();
        
        // Agrego la información adicional
        String tipoPlato = esVegetariano ? "Vegetariano" : "No vegetariano";
        
        return detallesPadre + " | Tipo: " + tipoPlato;
    }
}