package vista;


import java.util.Scanner;
import controlador.*;


public class VistaBuscarNombre {
    private BuscarProducto bp;
    Scanner us = new Scanner(System.in);

    public VistaBuscarNombre(BuscarProducto bp) {
        this.bp = bp;
    }
    
    
    
    
    public void buscar(){
        System.out.println("Ingrese el nombre del producto que desea buscar: ");
        String nombre = us.nextLine().toLowerCase();
        bp.buscarProducto(nombre);       
    }
}
