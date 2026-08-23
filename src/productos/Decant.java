
package productos;
public class Decant extends Productos{
    //Atributos de los decants
    private String tamaño;
    private String tipoAtomizador;
    
    //Creacion del constructor parametrizado invocando clase padre 
    public Decant(String tamaño, String tipoAtomizador, int cantidad, String nombre, double precio, String marca, String concentracion) {
        super( cantidad, nombre, precio, marca, concentracion);
        this.tamaño = tamaño;
        this.tipoAtomizador = tipoAtomizador;
    }
    //Getters y setters 

    public String getTamaño() {
        return tamaño;
    }

    public String getTipoAtomizador() {
        return tipoAtomizador;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public void setTipoAtomizador(String tipoAtomizador) {
        this.tipoAtomizador = tipoAtomizador;
    }
    
    @Override
    public void mostrarInfo (){
        System.out.println("ID:           " + getId());
        System.out.println("Nombre:       " + getNombre());
        System.out.println("Marca:        " + getMarca());
        System.out.println("Precio:       " + getPrecio());
        System.out.println("Concentracion: " + getConcentracion());
        System.out.println("Tamaño:       " + this.tamaño);
        System.out.println("Tipo de atomizador: " + this.tipoAtomizador);
        System.out.println("Cantidad:     " + getCantidad());
    }
    
  
    
}
