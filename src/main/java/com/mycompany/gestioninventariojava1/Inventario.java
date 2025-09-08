package com.mycompany.gestioninventariojava1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Inventario {
    private HashMap<String, Producto> productos;

    public Inventario() {
        productos = new HashMap<>();
    }

    public void agregarProducto(Producto producto) {
        if (producto != null) {
            productos.put(producto.getCodigo(), producto);
            System.out.println("Producto agregado correctamente.");
        }
    }

    public void eliminarProducto(String codigo) {
        if (productos.remove(codigo) != null) {
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("No se encontró un producto con ese código.");
        }
    }

    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }

    public List<Producto> buscarPorNombre(String nombre) {
        List<Producto> resultados = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (Producto p : productos.values()) {
                System.out.println(p);
            }
        }
    }

    public void generarInforme() {
        double valorTotal = 0;
        System.out.println("----- Informe de Inventario -----");
        for (Producto p : productos.values()) {
            valorTotal += p.getPrecio() * p.getCantidad();
            if (p.getCantidad() < 5) {
                System.out.println("Producto con bajo stock: " + p);
            }
        }
        System.out.println("Valor total del inventario: $" + valorTotal);
    }
}