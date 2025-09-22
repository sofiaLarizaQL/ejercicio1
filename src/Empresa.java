//Abstracción de la clase
public class Empresa {
    public int codigo;
    public String nombre;
    public String ruc;
    public String origen;
    public String tamanio;
    
    // constructor
    public Empresa(){} // constructor vacío
    public Empresa(int cod, String nombre){
        this.codigo = cod;
        this.nombre = nombre;
    }    
   //encapsular a través de métodos get y set   
}
