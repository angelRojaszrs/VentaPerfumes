
package ventaperfumes;

import java.util.Scanner;
import productos.Decant;
import productos.Perfume;
import productos.Productos;
import java.util.ArrayList;

public class VentaPerfumes {
    public static void main(String[] args) {
        //Importo mi sccaner
        Scanner sc = new Scanner(System.in);
        // Y gestor 
        GestorPerfumes gp = new GestorPerfumes();
         
        // Inicializae un arrayLista de productos, se uso este forma de llenar los productos porque 
        // No sabemos cuantos prodcutos va estar agregando, el usuario
        ArrayList<Productos> Productos = new ArrayList<>();
         
        // Menú para perfumes
        int opcion = 0;
        // Contador de cuantos perfumes van registrados
        int i = 0;
        System.out.println("=== Bienvenido al Sistema de Permufes ===");
        while(opcion != 4){ // Se metio un menu dentro de un ciclo para que se este repitiendo
            System.out.println("Menú: ");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Mostrar stock");
            System.out.println("3. Inventario");
            System.out.println("4. Salir");
            System.out.print("Ingresa la opcion que desees: ");
            opcion = sc.nextInt();
            
            switch (opcion){ // De igual forma se hizo un switch para hacer lo que ingreso el usuario
                case 1: 
                    System.out.print("Ingresa que deseas registrar (Perfume o Decant): ");
                    String opcion1 = sc.next();
                    switch (opcion1.toLowerCase().trim()){
                        case "perfume":
                            System.out.print("Nombre: ");
                            String nombre = sc.next();
                            System.out.print("Precio: ");
                            double precio = sc.nextDouble();
                            System.out.print("Marca: ");
                            String marca = sc.next();
                            System.out.print("Concentracion: ");
                            String concentracion = sc.next();
                            System.out.print("Presentacion (Set/Sencillo): ");
                            String presentacion = sc.next();
                            System.out.print("Estado (Sellado/Usado): ");
                            String estado = sc.next();
                            System.out.print("Cantidad de perfumes: ");
                            int cantidad = sc.nextInt();
                            Productos.add(new Perfume(presentacion,estado,cantidad,nombre,precio,marca,concentracion));
                            System.out.println("---Perfume Registrado---");
                            gp.registrar(Productos.get(i));
                            i += 1;
                            break;
                        case "decant":
                            System.out.print("Nombre: ");
                            String nombre2 = sc.next();
                            System.out.print("Precio: ");
                            double precio2 = sc.nextDouble();
                            System.out.print("Marca: ");
                            String marca2 = sc.next();
                            System.out.print("Concentracion: ");
                            String concentracion2 = sc.next();
                            System.out.print("Tamaño (C/M/G): ");
                            String tamaño = sc.next();
                            System.out.print("Tipo de atomizador (Cristal/Plastico): ");
                            String atomizador = sc.next();
                            System.out.print("Cantidad de Decants: ");
                            int cantidad2 = sc.nextInt();
                            Productos.add(new Decant(tamaño,atomizador,cantidad2,nombre2,precio2,marca2,concentracion2));
                            System.out.println("---Decant Registrado---");
                            gp.registrar(Productos.get(i));
                            i += 1;
                            break;
                        default:
                            System.out.println("Error: Opcion no encontrada");
                            break;
                    }
                    break;
                case 2:
                    System.out.println("----Stock de Productos----");
                    for (Productos p : Productos) {
                        p.mostrarInfo();
                    }
                    System.out.println("--------------------------");
                    break;
                case 3: 
                    System.out.print("Ingresa el Id del producto que desees hacer el investario: ");
                    int id = sc.nextInt();
                    for (int j = 0; j < Productos.size(); j++) {
                        if (id == Productos.get(j).getId()){
                            System.out.println("Producto encontrado");
                            System.out.print("Ingresa el investario actual: ");
                            int inventario = sc.nextInt();
                            Productos.get(j).setCantidad(inventario);
                            System.out.println("Inventario Actualizado");
                            break; // Para que salga si ya encontro el prodcuto
                        }
                    }
                    break;
                case 4:
                    System.out.println("Saliendo del Sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
    
}
