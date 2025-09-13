package vista;

import modelo.Inventario;
import modelo.Producto;
import controlador.*;
import java.util.Scanner;


public class VistaAgregarProducto {
    
    private Inventario inventario;
    

    public VistaAgregarProducto(Inventario inventario) {
        this.inventario = inventario;
        
    }
    Scanner us = new Scanner(System.in);
    ValidacionUsusario vUsuario = new ValidacionUsusario();
    
    public void agregarProducto(){
        
        
        System.out.print("Ingrese el codigo del producto: ");
        String codigo;
        String nombre;
        int precio;
                    codigo = us.nextLine().trim();

                    System.out.print("Ingrese el nombre del producto: ");
                    nombre = us.nextLine().trim();

                    System.out.print("Ingrese el valor del producto: ");
                    precio = vUsuario.vUsuario(0, 999999999); 

                    Producto nuevoProducto = new Producto(codigo, nombre, precio);

                    AgregarAlInventario agregar = new AgregarAlInventario(inventario, nuevoProducto);
                    agregar.ejecutar();
    }
    
}
