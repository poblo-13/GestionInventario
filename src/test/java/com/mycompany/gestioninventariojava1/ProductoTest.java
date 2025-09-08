package com.mycompany.gestioninventariojava1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    public void testCrearProducto() {
        Producto p = new Producto("P01", "Teclado", "Mecánico", 25000, 10);

        assertEquals("P01", p.getCodigo());
        assertEquals("Teclado", p.getNombre());
        assertEquals("Mecánico", p.getDescripcion());
        assertEquals(25000, p.getPrecio());
        assertEquals(10, p.getCantidad());
    }

    @Test
    public void testActualizarPrecio() {
        Producto p = new Producto("P02", "Mouse", "Inalámbrico", 10000, 5);
        p.actualizarPrecio(12000);

        assertEquals(12000, p.getPrecio());
    }

    @Test
    public void testActualizarCantidad() {
        Producto p = new Producto("P03", "Monitor", "24 pulgadas", 80000, 3);
        p.actualizarCantidad(7);

        assertEquals(7, p.getCantidad());
    }
}
