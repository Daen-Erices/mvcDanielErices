package controlador;

//Esta clase llama a la funcion para agregar al carrito
import modelo.*;
import controlador.interfaces.Comando;

public class AgregarAlInventario implements Comando {
 private Inventario inventario;
 private Producto producto;
 
 public AgregarAlInventario(Inventario inventario, Producto producto){
     this.inventario = inventario;
     this.producto = producto;
 }

 @Override
 public void ejecutar(){
    inventario.agregarProducto(producto);
    System.out.println("Producto agregado al inventario: " + producto.getNombre());
}
    
    
}
