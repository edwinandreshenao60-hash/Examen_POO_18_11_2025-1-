package Ejercicios_POO.Examen_Practico_Foodie_Delivery;

public class GestorPedidos {
    // Array de objetos tipo ItemMenu (array de objetos)
    private ItemMenu[] items;
    private int contador;
    
    // Constructor: inicializo el array con un tamaño fijo
    public GestorPedidos(int capacidad) {
        items = new ItemMenu[capacidad];
        contador = 0;
    }
    
    // Método para agregar un item al pedido
    public void agregarItem(ItemMenu item) {
        // Verifico si hay espacio en el array
        if (contador < items.length) {
            items[contador] = item;
            contador++;
            System.out.println("Item agregado correctamente.");
        } else {
            System.out.println("El pedido está lleno. No se pueden agregar más items.");
        }
    }
    
    // Método para mostrar todos los items del pedido
    public void mostrarPedido() {
        System.out.println("\n___________ PEDIDO ACTUAL ___________");
        
        // Se recorre el array de objetos
        for (int i = 0; i < contador; i++) {
            // Aquí ocurre el polimorfismo
            System.out.println(items[i].obtenerDetalles());
        }
        
        System.out.println("___________________________________\n");
    }
    
    // Método para calcular el precio total del pedido
    public double calcularTotal() {
        double total = 0.0;
        
        // Recorremos el array y sumamos los precios
        for (int i = 0; i < contador; i++) {
            total = total + items[i].getPrecio();
        }
        
        return total;
    }
    
    // Método GET para obtener la cantidad de items
    public int getContador() {
        return contador;
    }
}