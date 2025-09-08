package com.mycompany.gestioninventariojava1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class InventarioTest {

    @Test
    public void testAgregarProducto() {
        Inventario inv = new Inventario();
        Producto p = new Producto("P01", "Teclado", "Mecánico", 25000, 10);
        inv.agregarProducto(p);

        assertEquals(p, inv.buscarPorCodigo("P01"));
    }

    @Test
    public void testEliminarProducto() {
        Inventario inv = new Inventario();
        Producto p = new Producto("P02", "Mouse", "Óptico", 12000, 5);
        inv.agregarProducto(p);

        inv.eliminarProducto("P02");
        assertNull(inv.buscarPorCodigo("P02"));
    }

    @Test
    public void testBuscarPorNombre() {
        Inventario inv = new Inventario();
        Producto p1 = new Producto("P03", "Monitor", "24 pulgadas", 80000, 3);
        Producto p2 = new Producto("P04", "Monitor Gamer", "144hz", 150000, 2);
        inv.agregarProducto(p1);
        inv.agregarProducto(p2);

        List<Producto> resultados = inv.buscarPorNombre("Monitor");
        assertEquals(2, resultados.size());
    }

    @Test
    public void testListarProductos() {
        Inventario inv = new Inventario();
        Producto p = new Producto("P05", "Impresora", "Multifuncional", 60000, 4);
        inv.agregarProducto(p);

        assertFalse(inv.buscarPorNombre("Impresora").isEmpty());
    }
}
