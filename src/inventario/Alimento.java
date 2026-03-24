package inventario;

public class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, String fechaCaducidad) {
        super(nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Alimento: " + nombre +
                " | Precio: $" + precio +
                " | Caduca: " + fechaCaducidad);
    }
}