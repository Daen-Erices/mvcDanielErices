package vista;

import java.util.Scanner;
import controlador.*;

public class VistaEliminarProducto {

    private EliminarDelInventario em;
    private final Scanner us = new Scanner(System.in);

    public VistaEliminarProducto(EliminarDelInventario em) {
        this.em = em;
    }

    public void eliminarProducto() {
        System.out.println("\n--- Eliminar Producto ---");
        System.out.print("Ingrese el codigo del producto a eliminar: ");
        String codigo = us.nextLine();
        boolean eliminado = em.ejecutar(codigo);
        if (eliminado) {
            System.out.println("Producto eliminado con exito.");
        } else {
            System.out.println("Error: No se encontro un producto con ese codigo.");
        }
    }

}
