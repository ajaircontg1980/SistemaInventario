package inventario;

public class Main {
    public static void main(String[] args) {

        // Polimorfismo: mismo tipo, diferentes comportamientos
        Producto p1 = new Electronico("Laptop", 15000, 12);
        Producto p2 = new Alimento("Leche", 25, "25/03/2026");
        Producto p3 = new Ropa("Playera", 200, "M");

        p1.mostrarInfo();
        p2.mostrarInfo();
        p3.mostrarInfo();
    }
}