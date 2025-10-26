package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.ArrayList;
import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class ComboTest {
	@Test
    void testGetNombreCombo() {
        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(new ProductoMenu("corral", 14000));

        Combo combo = new Combo("combo corral", 0.10, items);

        assertEquals("combo corral", combo.getNombre());
    }

    @Test
    void testPrecioConDescuento() {
        ProductoMenu hamburguesa = new ProductoMenu("corral", 14000);
        ProductoMenu papas = new ProductoMenu("papas medianas", 5500);
        ProductoMenu gaseosa = new ProductoMenu("gaseosa", 5000);

        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(hamburguesa);
        items.add(papas);
        items.add(gaseosa);

        Combo combo = new Combo("combo corral", 0.10, items);

        int sinDescuento = 14000 + 5500 + 5000;      // 24500
        int esperado = (int)(sinDescuento * (1 - 0.10)); // 22050

        assertEquals(esperado, combo.getPrecio());
    }

    @Test
    void testGenerarTextoFacturaCombo() {
        ProductoMenu hamburguesa = new ProductoMenu("corral", 14000);
        ProductoMenu papas = new ProductoMenu("papas medianas", 5500);

        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(hamburguesa);
        items.add(papas);

        Combo combo = new Combo("combo corral", 0.10, items);

        int sinDescuento = 14000 + 5500;           // 19500
        int precioFinal = (int)(sinDescuento * (1 - 0.10)); // 17550

        StringBuilder sb = new StringBuilder();
        sb.append("Combo combo corral\n");
        sb.append(" Descuento: 0.1\n");
        sb.append("            " + precioFinal + "\n");

        assertEquals(sb.toString(), combo.generarTextoFactura());
    }

    @Test
    @DisplayName("Descuento inválido lanza excepción")
    void testDescuentoInvalido() {
        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(new ProductoMenu("corral", 14000));

        IllegalArgumentException e = assertThrows(
            IllegalArgumentException.class,
            () -> new Combo("combo raro", 2.0, items)
        );

        assertEquals("El descuento debe estar entre 0 y 1.", e.getMessage());
    }
}
