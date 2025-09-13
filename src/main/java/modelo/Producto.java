package modelo;


public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    
    //Constructor

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }
    
    
    //Getters
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public double getPrecio(){return precio;}
    
    //setters
    public void setPrecio(double precio){this.precio = precio; }
    
    //Da la descripcion del producto
    public String descripcion(){
        return "Codigo: "+ codigo +
                " Nombre: " + nombre +
                " Precio: $" + precio;
    }
    
    
  
}
