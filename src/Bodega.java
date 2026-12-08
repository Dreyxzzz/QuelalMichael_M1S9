public class Bodega {
    private String nombre;
    private int capacidad;
    private Producto[] productos;
    private int contador;

    public Bodega(String nombre) {
        this(nombre, 10);
    }

    public Bodega(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.productos = new Producto[capacidad];
        this.contador = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean agregarProducto(Producto p) {
        if (contador < capacidad) {
            productos[contador] = p;
            contador++;
            return true;
        }
        return false;
    }

    public boolean despacharProducto(String codigo, int monto) {
        for (int i = 0; i < contador; i++) {
            if (productos[i].getCodigo().equals(codigo)) {
                return productos[i].despachar(monto);
            }
        }
        return false;
    }

    public void listarInventario() {
        System.out.println("=== Inventario de " + nombre + " ===");
        for (int i = 0; i < contador; i++) {
            System.out.println(productos[i].toString());
        }
    }
}