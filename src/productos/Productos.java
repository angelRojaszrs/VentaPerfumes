
package productos;
//Clase padre de productos de perfumeria 
public abstract class Productos {
    //atributos generales de productos
    private int id;
    private String nombre;
    private double precio;
    private String marca;
    private String concentracion ;
    private static int contadorProductos;
 
    //Constructor parametrizado
    public Productos(String nombre, double precio, String marca, String concentracion) {
        //Voy asignando el id automaticamente por cada producto
        this.id =++contadorProductos;
        this.nombre = nombre;
        this.precio = precio;
        this.marca = marca;
        this.concentracion = concentracion;

    }
    //Getters y setters 
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getMarca() {
        return marca;
    }

    public String getConcentracion() {
        return concentracion;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setConcentracion(String concentracion) {
        this.concentracion = concentracion;
    }

    //Creo mi metodo abstracto que muestre la informacion
    public abstract void mostrarInfo();
    

}
