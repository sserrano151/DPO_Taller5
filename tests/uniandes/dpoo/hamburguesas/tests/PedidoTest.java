package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.nio.file.Files;
import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class PedidoTest {
	 @Test
	    void testGetNombreClienteYIdPedido() {
	        Pedido p1 = new Pedido("Santiago", "Calle 123");
	        Pedido p2 = new Pedido("Ana", "Cra 45");

	        assertEquals("Santiago", p1.getNombreCliente());
	        assertEquals(p1.getIdPedido() + 1, p2.getIdPedido());
	    }

	    @Test
	    void testPrecioTotalPedido() {
	        Pedido pedido = new Pedido("Santiago", "Calle 123");
	        pedido.agregarProducto(new ProductoMenu("corral", 14000));
	        pedido.agregarProducto(new ProductoMenu("papas medianas", 5500));

	        assertEquals(23205, pedido.getPrecioTotalPedido());
	    }

	    @Test
	    void testGenerarTextoFacturaPedido() {
	        Pedido pedido = new Pedido("Santiago", "Calle 123");
	        ProductoMenu p1 = new ProductoMenu("corral", 14000);
	        ProductoMenu p2 = new ProductoMenu("papas medianas", 5500);

	        pedido.agregarProducto(p1);
	        pedido.agregarProducto(p2);

	        StringBuilder sb = new StringBuilder();
	        sb.append("Cliente: Santiago\n");
	        sb.append("Dirección: Calle 123\n");
	        sb.append("----------------\n");
	        sb.append("corral\n");
	        sb.append("            14000\n");
	        sb.append("papas medianas\n");
	        sb.append("            5500\n");
	        sb.append("----------------\n");
	        sb.append("Precio Neto:  19500\n");
	        sb.append("IVA:          3705\n");
	        sb.append("Precio Total: 23205\n");

	        assertEquals(sb.toString(), pedido.generarTextoFactura());
	    }

	    @Test
	    void testGuardarFactura() throws Exception {
	        Pedido pedido = new Pedido("Santiago", "Calle 123");
	        pedido.agregarProducto(new ProductoMenu("corral", 14000));
	        pedido.agregarProducto(new ProductoMenu("papas medianas", 5500));

	        File tmp = new File("factura_test.txt");
	        pedido.guardarFactura(tmp);

	        String contenido = new String(Files.readAllBytes(tmp.toPath()));
	        assertEquals(pedido.generarTextoFactura(), contenido);

	        tmp.delete();
	    }
}
