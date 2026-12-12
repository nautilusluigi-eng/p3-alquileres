package pit2027;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class ListaAlquileresTest {

    private GestorAlquileresApp gestor;
    private Cliente cliente;
    private Vehiculo vehiculo;

    @Before
    public void prepararGestor() {
        gestor = new GestorAlquileresApp();
        cliente = new Cliente("Cliente de prueba", "999");
        vehiculo = gestor.obtenerVehiculos("Turismo", Categoria.NORMAL)[0];
    }

    private Alquiler crearAlquiler(int dia) {
        return new Alquiler(vehiculo, cliente, LocalDate.of(2026, 12, dia), LocalDate.of(2026, 12, dia + 1));
    }

    @Test
    public void ceroAlquileresDaUnaListaVacia() {
        assertTrue(gestor.obtenerAlquileres().isEmpty());
    }

    @Test
    public void unAlquilerConservaClienteYVehiculo() {
        Alquiler alquiler = crearAlquiler(1);
        gestor.agregarAlquiler(alquiler);

        List<Alquiler> lista = gestor.obtenerAlquileres();

        assertEquals(1, lista.size());
        assertSame(alquiler, lista.get(0));
        assertSame(cliente, lista.get(0).getCliente());
        assertSame(vehiculo, lista.get(0).getVehiculo());
    }

    @Test
    public void variosAlquileresEnOrdenDeRegistro() {
        Alquiler a1 = crearAlquiler(1);
        Alquiler a2 = crearAlquiler(5);
        Alquiler a3 = crearAlquiler(9);
        gestor.agregarAlquiler(a1);
        gestor.agregarAlquiler(a2);
        gestor.agregarAlquiler(a3);

        List<Alquiler> lista = gestor.obtenerAlquileres();

        assertEquals(3, lista.size());
        assertSame(a1, lista.get(0));
        assertSame(a2, lista.get(1));
        assertSame(a3, lista.get(2));
    }

    @Test
    public void masDeMilAlquileresSinLimite() {
        for (int i = 0; i < 1500; i++) {
            gestor.agregarAlquiler(crearAlquiler(1));
        }
        assertEquals(1500, gestor.obtenerAlquileres().size());
    }

    @Test
    public void vaciarLaListaDevueltaNoCambiaElGestor() {
        gestor.agregarAlquiler(crearAlquiler(1));

        gestor.obtenerAlquileres().clear();

        assertEquals(1, gestor.obtenerAlquileres().size());
    }
}