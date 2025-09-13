package vista;

import modelo.*;
import java.util.List;



public class VistaInventario {
    
    private Inventario inventario = new Inventario();
    
    public VistaInventario(Inventario inventario){
        this.inventario = inventario;
    }
    
    public void listaInventario(){
        System.out.println("**** Listado completo del Inventario ****");
        List<Producto> todosLosProductos = inventario.generarInventario();
        if(todosLosProductos.isEmpty()){
            System.out.println("El inventario esta vacio");
        } else {
            for(Producto prod : todosLosProductos){
                System.out.println(prod.descripcion());
            }
        }
    }
    


}
