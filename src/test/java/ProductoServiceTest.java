import com.PruebasSoftware.ProductoRepository;
import com.PruebasSoftware.ProductoService;
import com.PruebasSoftware.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProductoServiceTest {

    @Test
    void testConsultaExitosa() {
        ProductoRepository repo = mock(ProductoRepository.class);
        when(repo.findById(1)).thenReturn(new Producto(1, "Laptop"));

        ProductoService service = new ProductoService(repo);
        String resultado = service.consultarProducto(1);

        assertEquals("Laptop", resultado);
    }

    @Test
    void testIdInvalido() {
        ProductoRepository repo = mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        String resultado = service.consultarProducto(0);
        assertEquals("Ingrese un ID válido", resultado);
    }

    @Test
    void testProductoNoEncontrado() {
        ProductoRepository repo = mock(ProductoRepository.class);
        when(repo.findById(99)).thenReturn(null);

        ProductoService service = new ProductoService(repo);
        String resultado = service.consultarProducto(99);

        assertEquals("Producto no encontrado", resultado);
    }

    @Test
    void testIdNulo() {
        ProductoRepository repo = mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        String resultado = service.consultarProducto(null);
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}
