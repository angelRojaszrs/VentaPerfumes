
package productos;
public class Perfume extends Productos{
    //Atributos propios de un perfume 
    private String presentacion;
    private String estado;

    //Constructor parametrizado
    public Perfume(String presentacion,String estado, int cantidad, String nombre,double precio,String marca,String concentracion) {
        super( cantidad, nombre, precio, marca, concentracion);
        this.presentacion = presentacion;
        this.estado = estado;
    }
    

    //Getters y setters
    public String getEstado() {    
        return estado;
    }
    
    public String getPresentacion (){
        return presentacion;
        
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    //Muestro la informacion de cada perfume
        @Override
    public void mostrarInfo() {
        System.out.println("ID:           " + getId());
        System.out.println("Nombre:       " + getNombre());
        System.out.println("Marca:        " + getMarca());
        System.out.println("Precio:       " + getPrecio());
        System.out.println("Concentracion: " + getConcentracion());
        System.out.println("Presentacion: " + this.presentacion);
        System.out.println("Estado:       " + this.estado);
        System.out.println("Cantidad:     " + getCantidad());
    }
    
    
}
