
package ventaperfumes;

import java.util.Scanner;
import productos.Decant;
import productos.Perfume;
import productos.Productos;

public class VentaPerfumes {
    public static void main(String[] args) {
        //Importo mi sccaner
         Scanner sc = new Scanner(System.in);
          System.out.println("PERFUME");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Concentracion: ");
        String concentracion = sc.nextLine();

        System.out.print("Presentacion (Set/Sencillo): ");
        String presentacion = sc.nextLine();

        System.out.print("Estado (Sellado/Usado): ");
        String estado = sc.nextLine();

        Productos p1 = new Perfume(
                presentacion,
                estado,
                nombre,
                precio,
                marca,
                concentracion);

        GestorPerfumes gp = new GestorPerfumes();

        gp.registrar(p1);

        System.out.println();
        
        // REGISTRAR UN DECANT
        System.out.println("DECANT");

        System.out.print("Nombre: ");
        String nombre2 = sc.nextLine();

        System.out.print("Precio: ");
        double precio2 = sc.nextDouble();
        sc.nextLine();

        System.out.print("Marca: ");
        String marca2 = sc.nextLine();

        System.out.print("Concentracion: ");
        String concentracion2 = sc.nextLine();

        System.out.print("Tamaño (C/M/G): ");
        String tamaño = sc.nextLine();

        System.out.print("Tipo de atomizador (Cristal/Plastico): ");
        String atomizador = sc.nextLine();

        Productos p2 = new Decant(
                tamaño,
                atomizador,
                nombre2,
                precio2,
                marca2,
                concentracion2);

        gp.registrar(p1, p2);

        System.out.println();
        // REGISTRAR VARIOS PRODUCTOS
        Productos p3 = new Perfume(
                "Set",
                "Sellado",
                "Club de Nuit",
                1200,
                "Armaf",
                "EDP");

        Productos[] productos = {
            p1,
            p2,
            p3
        };

        gp.registrar(productos);

    
    }
    
}
