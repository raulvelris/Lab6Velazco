package sebas.lab.testing;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.List;

public class GestionBibliotecaTest {

    // 1. calcularPrecioConDescuento()
    // 1.1 Precio sin descuento
    @Test
    public void testCalcularPrecioConDescuento_sinDescuento() {
        GestionBiblioteca g = new GestionBiblioteca();
        double resultado = g.calcularPrecioConDescuento(100.0, 0.0);
        assertEquals(100.0, resultado, 0.0001);
    }
    // 1.2 Precio con 50% de descuento
    @Test
    public void testCalcularPrecioConDescuento_con50Porciento() {
        GestionBiblioteca g = new GestionBiblioteca();
        double resultado = g.calcularPrecioConDescuento(200.0, 50.0);
        assertEquals(100.0, resultado, 0.0001);
    }
    // 1.3 Excepción precio negativo
    @Test(expected = IllegalArgumentException.class)
    public void testCalcularPrecioConDescuento_precioNegativoLanzaExcepcion() {
        GestionBiblioteca g = new GestionBiblioteca();
        g.calcularPrecioConDescuento(-10.0, 10.0);
    }

    // 2. estaDisponible()
    // 2.1 Libro no agregado
    @Test
    public void testEstaDisponible_libroNoAgregado() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertFalse(g.estaDisponible("El Quijote"));
    }
    // 2.2 Libro agregado
    @Test
    public void testEstaDisponible_libroDisponibleLuegoDeAgregar() {
        GestionBiblioteca g = new GestionBiblioteca();
        g.agregarLibro("El Quijote");
        assertTrue(g.estaDisponible("El Quijote"));
    }

    // 3. agregarLibro()
    // 3.1 Libro agregado exitosamente
    @Test
    public void testAgregarLibro_exitoso() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertTrue(g.agregarLibro("Clean Code"));
        assertTrue(g.estaDisponible("Clean Code"));
    }
    // 3.2 Libro duplicado
    @Test
    public void testAgregarLibro_duplicadoRetornaFalse() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertTrue(g.agregarLibro("Refactoring"));
        assertFalse(g.agregarLibro("Refactoring"));
    }

    // 4. obtenerCategoriaLector()
    // 4.1 0 libros → "Principiante"
    @Test
    public void testObtenerCategoriaLector_principiante() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertEquals("Principiante", g.obtenerCategoriaLector(0));
    }
    // 4.2 5 libros → "Intermedio"
    @Test
    public void testObtenerCategoriaLector_intermedio() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertEquals("Intermedio", g.obtenerCategoriaLector(5));
    }
    // 4.3 25 libros → "Avanzado"
    @Test
    public void testObtenerCategoriaLector_avanzado() {
        GestionBiblioteca g = new GestionBiblioteca();
        assertEquals("Avanzado", g.obtenerCategoriaLector(25));
    }

    // 5. obtenerLibrosDisponibles()
    // 5.1 Lista vacía inicialmente
    @Test
    public void testObtenerLibrosDisponibles_listaVaciaInicialmente() {
        GestionBiblioteca g = new GestionBiblioteca();
        List<String> lista = g.obtenerLibrosDisponibles();
        assertNotNull(lista);
        assertTrue(lista.isEmpty());
    }
    // 5.2 Retorna una copia (modificaciones externas no afectan)
    @Test
    public void testObtenerLibrosDisponibles_retornaCopiaInmutableExternamente() {
        GestionBiblioteca g = new GestionBiblioteca();
        g.agregarLibro("DDD");
        List<String> lista = g.obtenerLibrosDisponibles();
        int originalSize = lista.size();
        // Intentar modificar la copia no debería afectar al interno
        lista.add("Otro");
        assertEquals(originalSize + 1, lista.size()); // la copia cambia
        // Pedimos nuevamente al objeto, debe mantener su estado original
        List<String> lista2 = g.obtenerLibrosDisponibles();
        assertEquals(1, lista2.size());
        assertTrue(lista2.contains("DDD"));
    }
}
