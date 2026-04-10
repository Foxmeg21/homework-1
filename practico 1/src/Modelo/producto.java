package Modelo;

public class producto {
    private String nombre;
    private double precio;
    private int stock;

    public producto(String nombre, int stock, double precio) {
        this.nombre = nombre;
        setStock(stock);
        setPrecio(precio);
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getStock() { return stock; }
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: El stock no puede ser negativo.");
            this.stock = 0;
        }
    }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio no puede ser negativo.");
            this.precio = 0;
        }
    }

    public void vender(int cantidad) {
          if (cantidad <= 0) {
              System.out.println("Error: La cantidad a vender debe ser mayor a 0.");
          } else if (cantidad <= this.stock) {
              this.stock -= cantidad;
              double total = cantidad * this.precio;
              System.out.println("Venta exitosa: " + cantidad + " unidad/es de " + nombre);
              System.out.println("Total a cobrar: $" + total);
          } else {
              System.out.println("Error: Stock insuficiente. Solo quedan " + stock + " unidades.");
          }
    }
    public void reponer(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
            System.out.println("Reposicion exitosa. Nuevo stock de " + nombre + ": " + stock);
        } else {
            System.out.println("Error: La cantidad a reponer debe ser positiva.");
        }

    }
    public void mostrarInfo() {
        System.out.println("Producto: " + nombre + " | Stock: " + stock + " | Precio: $" + precio);
    }
}
