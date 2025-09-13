package controlador;

//Esta clase realiza la busqueda del producto 
import modelo.*;
import java.util.List;


public class BuscarProducto {
    private Inventario inventario;
    
    public BuscarProducto(Inventario inventario){
        this.inventario = inventario;
    }
    
    public void buscarProducto(String nombre){
        List<Producto> resultado = inventario.buscarProductoNombre(nombre);
        if(resultado.isEmpty()){
            System.out.println("No se han encontrado producotos que coinciden con el nombre: '" + nombre + "'");
        }else{
            System.out.println("Se han encontrado " + resultado.size() + " producto");
            for(Producto prod : resultado){
                System.out.println(prod.descripcion());
            }
        }
        
    }
    
}
