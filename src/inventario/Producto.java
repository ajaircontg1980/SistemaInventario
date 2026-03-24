package inventario;

// Clase abstracta que representa un producto general
public abstract class Producto {
    protected String nombre;
    protected double precio;

    // Constructor
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método abstracto (polimorfismo)
    public abstract void mostrarInfo();
}