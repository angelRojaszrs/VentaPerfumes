
package ventaperfumes;
import productos.Productos;
public class GestorPerfumes {
     // Registrar un producto
    public void registrar(Productos p) {
        System.out.println("Producto registrado:");
        p.mostrarInfo();
    }

    // Registrar dos productos
    public void registrar(Productos p1, Productos p2) {
        System.out.println("Productos registrados:");
        p1.mostrarInfo();
        p2.mostrarInfo();
    }

    // Registrar varios productos
    public void registrar(Productos[] productos) {
        System.out.println("Productos registrados:");

        for (Productos p : productos) {
            p.mostrarInfo();
        }
    }
}
