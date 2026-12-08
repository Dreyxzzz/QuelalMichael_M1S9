import java.time.LocalDate;

public class Producto {
    private static int contadorProductos = 0;
    private String codigo;
    private String nombre;
    private int cantidad;
    private LocalDate fechaCaducidad;

    public Producto(String codigo, String nombre) {
        this(codigo, nombre, 0, null);
    }

    public Producto(String codigo, String nombre, int cantidad, LocalDate fechaCaducidad) {
        this.codigo = codigo;
        setNombre(nombre);
        this.cantidad = cantidad;
        this.fechaCaducidad = fechaCaducidad;
        contadorProductos++;
    }

    public static int getContadorProductos() {
        return contadorProductos;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            System.out.println("Error: el nombre no puede estar vacio.");
        } else {
            this.nombre = nombre;
        }
    }

    public int getCantidad() {
        return cantidad;
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public boolean ingresar(int monto) {
        if (monto > 0) {
            this.cantidad += monto;
            return true;
        }
        return false;
    }

    public boolean despachar(int monto) {
        if (monto > 0 && monto <= this.cantidad && !estaCaducado()) {
            this.cantidad -= monto;
            return true;
        }
        return false;
    }

    public boolean estaCaducado() {
        if (this.fechaCaducidad == null) {
            return false;
        }
        return this.fechaCaducidad.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | Cantidad: " + cantidad + " | Caduca: " + fechaCaducidad + " | Caducado: " + estaCaducado();
    }
}
