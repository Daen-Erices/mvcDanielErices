package com.mycompany.mvcdanielerices;

import modelo.*;
import controlador.*;
import vista.*;

public class MvcDanielErices {


    public static void main(String[] args) {

        // Crear un inventario compartido
        Inventario inventario = new Inventario();
       

        // Crear productos de prueba
        Producto p1 = new Producto("1", "Lapiz", 1000);
        Producto p2 = new Producto("2", "Cuaderno", 2000);
        Producto p3 = new Producto("3", "Borrador", 500);

        // Controladores
        AgregarAlInventario agregar1 = new AgregarAlInventario(inventario, p1);
        AgregarAlInventario agregar2 = new AgregarAlInventario(inventario, p2);
        AgregarAlInventario agregar3 = new AgregarAlInventario(inventario, p3);

        EliminarDelInventario eliminarCtrl = new EliminarDelInventario(inventario);
        BuscarProducto buscarCtrl = new BuscarProducto(inventario);

        // Vistas
        VistaEliminarProducto eliminarVista = new VistaEliminarProducto(eliminarCtrl);
        VistaBuscarNombre buscarVista = new VistaBuscarNombre(buscarCtrl);
        VistaInventario inventarioVista = new VistaInventario(inventario);
        VistaAgregarProducto agregarProducto = new VistaAgregarProducto(inventario);
        ValidacionUsusario validacion = new ValidacionUsusario();


        // Agregar productos iniciales
        agregar1.ejecutar();
        agregar2.ejecutar();
        agregar3.ejecutar();

        boolean salir = false;

        while (!salir) {
            System.out.println("\n**** MENU ****");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Ver inventario");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            int op = validacion.vUsuario(1, 5);

            switch (op) {
                case 1:
                  agregarProducto.agregarProducto();
                    break;
                case 2:
                    eliminarVista.eliminarProducto();
                    break;
                case 3:
                    buscarVista.buscar();
                    break;
                case 4:
                    inventarioVista.listaInventario();
                    break;
                case 5:
                    System.out.println("Muchas gracias por usar el programa!!!");
                    salir = true;
                    break;
            }
        }
    }
}
