package modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import modelo.interfaces.funciones;

public class Inventario implements funciones {

    private HashMap<String, Producto> productos;

    public Inventario() {
        productos = new HashMap<>();
    }

    //Esta funcion agrega los producto
    @Override
    public void agregarProducto(Producto producto) {
        if (producto != null) {
            productos.put(producto.getCodigo(), producto);
        }
    }

    //Metodo para eliminar productos
    public boolean eliminarProducto(String codigo) {
        if (productos.containsKey(codigo)) {
            productos.remove(codigo);
            return true;
        }
        return false;
    }

    //Buscar producto por codigo
    @Override
    public Producto buscarProducto(String codigo) {
        return productos.get(codigo);
    }

    //genera el inventario
    public List<Producto> generarInventario() {
        return new ArrayList<>(productos.values());
    }

    //Buscar productos por nombre
    public List<Producto> buscarProductoNombre(String nombre) {
        List<Producto> productoEncontrado = new ArrayList<>();
        String nombreMinuscula = nombre.toLowerCase();
        for (Producto producto : productos.values()) {
            if (producto.getNombre().toLowerCase().contains(nombreMinuscula)) {
                productoEncontrado.add(producto);
            }
        }
        return productoEncontrado;
    }


}
