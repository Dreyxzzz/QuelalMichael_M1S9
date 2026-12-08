import java.time.LocalDate;

public class AppBodega {
    public static void main(String[] args) {
        Donante d1 = new Donante("1790012345001", "Supermercados Quito", "Empresa");
        Donante d2 = new Donante("1723456789", "Carlos Mendoza");
        System.out.println(d1);
        System.out.println(d2);

        Bodega bodega = new Bodega("Centro Una Familia de Familias", 10);

        Producto p1 = new Producto("P01", "Arroz", 20, LocalDate.of(2027, 5, 10));
        Producto p2 = new Producto("P02", "Aceite", 15, LocalDate.of(2027, 3, 20));
        Producto p3 = new Producto("P03", "Leche", 10, LocalDate.of(2025, 1, 15));
        Producto p4 = new Producto("P04", "Kit Aseo", 8, null);
        Producto p5 = new Producto("P05", "Frazadas");
        p5.ingresar(12);

        bodega.agregarProducto(p1);
        bodega.agregarProducto(p2);
        bodega.agregarProducto(p3);
        bodega.agregarProducto(p4);
        bodega.agregarProducto(p5);

        bodega.listarInventario();

        System.out.println("\n--- Despachos ---");
        System.out.println("Despacho 1 (Normal): " + bodega.despacharProducto("P01", 5));
        System.out.println("Despacho 2 (Limite): " + bodega.despacharProducto("P04", 8));
        System.out.println("Despacho 3 (Erroneo - caducado): " + bodega.despacharProducto("P03", 2));

        System.out.println();
        bodega.listarInventario();

        System.out.println("\n--- Alias y == ---");
        Producto alias = p1;
        Producto copia = new Producto("P01", "Arroz", 15, LocalDate.of(2027, 5, 10));

        System.out.println("p1 == alias: " + (p1 == alias));
        System.out.println("p1 == copia: " + (p1 == copia));

        alias.ingresar(5);
        System.out.println("Nueva cantidad de p1 tras modificar alias: " + p1.getCantidad());

        System.out.println("\nTotal de productos creados: " + Producto.getContadorProductos());
    }
}