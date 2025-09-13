package controlador;

import modelo.*;

public class EliminarDelInventario {

    private Inventario inventario;

    public EliminarDelInventario(Inventario inventario) {
        this.inventario = inventario;


    }

    public boolean ejecutar(String codigo) {
        Producto eliminado = inventario.buscarProducto(codigo);
        if (eliminado != null) {
            inventario.eliminarProducto(codigo);
            System.out.println("Producto eliminado del inventario: " + eliminado.getNombre());
            return true;
        } else {
            System.out.println("No se encontró producto con código: " + codigo);
            return false;
        }
    }

}
