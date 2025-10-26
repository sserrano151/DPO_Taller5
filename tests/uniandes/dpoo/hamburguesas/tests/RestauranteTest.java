package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;


import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Restaurante;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
import uniandes.dpoo.hamburguesas.excepciones.YaHayUnPedidoEnCursoException;
import uniandes.dpoo.hamburguesas.excepciones.NoHayPedidoEnCursoException;


public class RestauranteTest {
	@Test
	void testCargaInformacionRestaurante() throws Exception {
	    Restaurante r = new Restaurante();
	    r.cargarInformacionRestaurante(
	        new File("data/ingredientes.txt"),
	        new File("data/menu.txt"),
	        new File("data/combos.txt")
	    );

	    assertTrue(r.getIngredientes().size() > 0);
	    assertTrue(r.getMenuBase().size() > 0);
	    assertTrue(r.getMenuCombos().size() > 0);
	}


    @Test
    void testFlujoCompletoPedido() throws Exception {
        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );

        r.iniciarPedido("Santiago", "Calle 123");
        Pedido enCurso = r.getPedidoEnCurso();

        assertNotNull(enCurso);

        assertEquals("Santiago", enCurso.getNombreCliente());

        ProductoMenu primeroMenu = r.getMenuBase().get(0);
        enCurso.agregarProducto(primeroMenu);

        int idPedido = enCurso.getIdPedido();

        r.cerrarYGuardarPedido();

        assertNull(r.getPedidoEnCurso());

        Pedido recuperado = r.getPedidoPorId(idPedido);
        assertNotNull(recuperado);
        assertEquals(idPedido, recuperado.getIdPedido());
    }

    @Test
    void testNoPermiteDosPedidosEnCurso() throws Exception {
        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );

        r.iniciarPedido("Santiago", "Calle 123");

        assertThrows(
            YaHayUnPedidoEnCursoException.class,
            () -> r.iniciarPedido("Ana", "Cra 45")
        );
    }

    @Test
    void testCerrarPedidoSinPedidoActivoLanzaExcepcion() throws Exception {
        Restaurante r = new Restaurante();
        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );

        assertThrows(
            NoHayPedidoEnCursoException.class,
            () -> r.cerrarYGuardarPedido()
        );
    }
}
