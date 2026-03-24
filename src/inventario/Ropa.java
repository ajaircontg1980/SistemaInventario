package inventario;

public class Ropa extends Producto {
    private String talla;

    public Ropa(String nombre, double precio, String talla) {
        super(nombre, precio);
        this.talla = talla;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Ropa: " + nombre +
                " | Precio: $" + precio +
                " | Talla: " + talla);
    }
}