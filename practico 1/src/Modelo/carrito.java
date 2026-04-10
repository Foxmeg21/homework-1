package Modelo;

public class carrito {
    private producto prod;
    private int cantidad;

    public carrito(producto prod, int cantidad) {
        this.prod = prod;
        setCantidad(cantidad);
    }

    public void setCantidad(int cantidad) {
        if (cantidad > 0) {
            this.cantidad = cantidad;
        } else {
            System.out.println("Error: La cantidad debe ser mayor a 0.");
            this.cantidad = 1;
        }
    }
    public double calcularTotal() {
        return prod.getPrecio() * this.cantidad;
    }
    public void mostrarResumen() {
        System.out.println("Resumen de Compra");
        System.out.println("Producto: " + prod.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total a pagar: $" + calcularTotal());
    }
}
