package uniandes.dpoo.hamburguesas.tests;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;
public class ProductoAjustadoTest {
	private ProductoMenu pm;
    private ProductoAjustado pa;

    @BeforeEach
    void setUp() {
        pm = new ProductoMenu("costeña", 20000);
        pa = new ProductoAjustado(pm);
    }

    @AfterEach
    void tearDown() {
        pa = null;
    }

    @Test
    void testGetNombre() {
        assertEquals("costeña", pa.getNombre());
    }

    @Test
    void testAgregarIngredienteValido() {
        boolean agregado = pa.agregarIngrediente(new Ingrediente("huevo", 2500));
        assertTrue(agregado);
    }

    @Test
    @DisplayName("Agregar ingrediente nulo lanza excepción")
    void testAgregarIngredienteNulo() {
        NullPointerException e = assertThrows(
            NullPointerException.class,
            () -> pa.agregarIngrediente(null)
        );
        assertEquals("El ingrediente no puede ser nulo.", e.getMessage());
    }

    @Test
    void testRemoverIngredienteValido() {
        pa.agregarIngrediente(new Ingrediente("huevo", 2500));
        boolean removido = pa.removerIngrediente("huevo");
        assertTrue(removido);
    }

    @Test
    @DisplayName("Remover ingrediente nulo lanza excepción")
    void testRemoverIngredienteNulo() {
        NullPointerException e = assertThrows(
            NullPointerException.class,
            () -> pa.removerIngrediente(null)
        );
        assertEquals("El nombre del ingrediente no puede ser nulo.", e.getMessage());
    }

    @Test
    void testGetPrecioConAgregados() {
        pa.agregarIngrediente(new Ingrediente("huevo", 2500));
        assertEquals(22500, pa.getPrecio());
    }

    @Test
    @DisplayName("Precio sin ingredientes extra")
    void testGetPrecioSinAgregados() {
        assertEquals(20000, pa.getPrecio());
    }

    @Test
    void testGenerarTextoFactura() {
        pa.agregarIngrediente(new Ingrediente("huevo", 2500));
        pa.removerIngrediente("tocineta");

        StringBuilder sb = new StringBuilder();
        sb.append("costeña\n");
        sb.append("    +huevo\n");
        sb.append("                2500\n");
        sb.append("    -tocineta\n");
        sb.append("            22500\n");

        assertEquals(sb.toString(), pa.generarTextoFactura());
    }
}
