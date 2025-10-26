package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class ProductoMenuTest {
	 @Test
	    public void testGettersBasicos() {
		 ProductoMenu p = new ProductoMenu("corral", 14000);
		 assertEquals("corral", p.getNombre(), "El nombre del producto debería ser 'corral'");
	        assertEquals(14000, p.getPrecio(), "El precio del producto debería ser 14000");
	    }
	 @Test
	    public void testGenerarTextoFacturaIncluyeNombreYPrecio() {
	        ProductoMenu p = new ProductoMenu("corral", 14000);

	        String facturaItem = p.generarTextoFactura();
	        assertTrue(facturaItem.contains("corral"),
	                "El texto de factura debe contener el nombre del producto");
	        assertTrue(facturaItem.contains("14000"),
	                "El texto de factura debe contener el precio del producto");
	    }
	 }

