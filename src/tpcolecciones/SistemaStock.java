package tpcolecciones;

import java.util.ArrayList;
import java.util.List;

enum CategoriaProducto {
    ALIMENTOS("Productos comestibles"),
    ELECTRONICA("Dispositivos electrónicos"),
    ROPA("Prendas de vestir"),
    HOGAR("Artículos para el hogar");

    private final String descripcion;

    CategoriaProducto(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}

class Producto {
    private String id;
    private String nombre;
    private double precio;
    private int cantidad;
    private CategoriaProducto categoria;

    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public void mostrarInfo() {
        System.out.println("ID: " + id + " | Nombre: " + nombre + " | Precio: $" + precio + 
                         " | Cantidad: " + cantidad + " | Categoría: " + categoria);
    }

    public String getId() { return id; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }
    public CategoriaProducto getCategoria() { return categoria; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}

class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        for (Producto p : productos) {
            p.mostrarInfo();
        }
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }

    public void eliminarProducto(String id) {
        productos.removeIf(p -> p.getId().equals(id));
        System.out.println("✓ Producto eliminado");
    }

    public void actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
            System.out.println("✓ Stock actualizado");
        }
    }

    public void filtrarPorCategoria(CategoriaProducto categoria) {
        System.out.println("\n--- PRODUCTOS POR CATEGORÍA: " + categoria + " ---");
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                p.mostrarInfo();
            }
        }
    }

    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }

    public Producto obtenerProductoConMayorStock() {
        Producto mayor = null;
        for (Producto p : productos) {
            if (mayor == null || p.getCantidad() > mayor.getCantidad()) {
                mayor = p;
            }
        }
        return mayor;
    }

    public void filtrarProductosPorPrecio(double min, double max) {
        System.out.println("\n--- PRODUCTOS ENTRE $" + min + " Y $" + max + " ---");
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                p.mostrarInfo();
            }
        }
    }

    public void mostrarCategoriasDisponibles() {
        System.out.println("\n--- CATEGORÍAS DISPONIBLES ---");
        for (CategoriaProducto cat : CategoriaProducto.values()) {
            System.out.println(cat + ": " + cat.getDescripcion());
        }
    }
}

public class SistemaStock {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        // 1. Crear 5 productos
        inv.agregarProducto(new Producto("P001", "Arroz", 500, 50, CategoriaProducto.ALIMENTOS));
        inv.agregarProducto(new Producto("P002", "Laptop", 2500, 10, CategoriaProducto.ELECTRONICA));
        inv.agregarProducto(new Producto("P003", "Remera", 800, 30, CategoriaProducto.ROPA));
        inv.agregarProducto(new Producto("P004", "Almohada", 1200, 25, CategoriaProducto.HOGAR));
        inv.agregarProducto(new Producto("P005", "Mouse", 1500, 15, CategoriaProducto.ELECTRONICA));

        // 2. Listar productos
        inv.listarProductos();

        // 3. Buscar por ID
        System.out.println("\n--- BUSCAR PRODUCTO P002 ---");
        Producto p = inv.buscarProductoPorId("P002");
        if (p != null) p.mostrarInfo();

        // 4. Filtrar por categoría
        inv.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);

        // 5. Eliminar producto
        inv.eliminarProducto("P003");
        inv.listarProductos();

        // 6. Actualizar stock
        inv.actualizarStock("P001", 100);

        // 7. Total de stock
        System.out.println("\n--- TOTAL STOCK DISPONIBLE: " + inv.obtenerTotalStock() + " ---");

        // 8. Producto con mayor stock
        Producto mayor = inv.obtenerProductoConMayorStock();
        System.out.println("\n--- PRODUCTO CON MAYOR STOCK ---");
        if (mayor != null) mayor.mostrarInfo();

        // 9. Filtrar por rango de precio
        inv.filtrarProductosPorPrecio(1000, 3000);

        // 10. Mostrar categorías
        inv.mostrarCategoriasDisponibles();
    }
}