package com.mycompany.gestioninventariojava1;

import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private static Inventario inventario = new Inventario();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1: agregarProducto(); break;
                case 2: eliminarProducto(); break;
                case 3: buscarProducto(); break;
                case 4: inventario.listarProductos(); break;
                case 5: inventario.generarInforme(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTIÓN DE INVENTARIO ===");
        System.out.println("1. Agregar producto");
        System.out.println("2. Eliminar producto");
        System.out.println("3. Buscar producto");
        System.out.println("4. Listar productos");
        System.out.println("5. Generar informe");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void agregarProducto() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Cantidad: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        Producto p = new Producto(codigo, nombre, descripcion, precio, cantidad);
        inventario.agregarProducto(p);
    }

    private static void eliminarProducto() {
        System.out.print("Ingrese el código del producto a eliminar: ");
        String codigo = scanner.nextLine();
        inventario.eliminarProducto(codigo);
    }

    private static void buscarProducto() {
        System.out.print("Buscar por nombre: ");
        String nombre = scanner.nextLine();
        List<Producto> resultados = inventario.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            for (Producto p : resultados) {
                System.out.println(p);
            }
        }
    }
}