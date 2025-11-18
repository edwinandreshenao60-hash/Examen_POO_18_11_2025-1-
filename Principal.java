package Ejercicios_POO.Examen_Practico_Foodie_Delivery;

public class Principal {
    public static void main(String[] args) {
        
        System.out.println("________________________________________");
        System.out.println("  BIENVENIDO A FOODIE DELIVERY");
        System.out.println("_________________________________________\n");
        
        GestorPedidos gestor = new GestorPedidos(10); // Aquí inicio y creo una instancia de GestorPedidos

        System.out.println("Creando el pedido...\n");
        
        // Aquí cargo unos datos iniciales y creo objetos de PlatoComida
        
        // Primer plato de comida
        PlatoComida plato1 = new PlatoComida("P001", "Pizza Margarita", 85.50, true);
        gestor.agregarItem(plato1);
        
        // Segundo plato de comida
        PlatoComida plato2 = new PlatoComida("P002", "Hamburguesa Doble", 120.00, false);
        gestor.agregarItem(plato2);
        
        // Aquí cargo unos datos iniciales y creo objetos de Bebida
        
        // Primera bebida
        Bebida bebida1 = new Bebida("B001", "Coca Cola", 25.50, 500);
        gestor.agregarItem(bebida1);
        
        // Segunda bebida
        Bebida bebida2 = new Bebida("B002", "Agua Natural", 15.00, 600);
        gestor.agregarItem(bebida2);
        
        System.out.println("\n");
        
        gestor.mostrarPedido(); // en esta parte se implementa el polimorfismo
        
        // muestro el pedido final y el total a pagar
        double total = gestor.calcularTotal();
        System.out.println("PRECIO TOTAL DEL PEDIDO: $" + total);
        
        System.out.println("\n______________________________________");
        System.out.println("  ¡GRACIAS POR SU PEDIDO!");
        System.out.println("________________________________________");
    }
}