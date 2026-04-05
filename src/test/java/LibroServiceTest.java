import com.PruebasSoftware.LibroRepository;
import com.PruebasSoftware.LibroService;
import com.PruebasSoftware.Libro;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LibroServiceTest {
    @Test
    void testConsultaExitosa() {
        LibroRepository repo = mock(LibroRepository.class);
        when(repo.findById(1)).thenReturn(new Libro(1, "El Quijote"));

        LibroService service = new LibroService(repo);
        String resultado = service.consultarLibro(1);

        assertEquals("El Quijote", resultado);
    }

    @Test
    void testIdInvalido() {
        LibroRepository repo = mock(LibroRepository.class);
        LibroService service = new LibroService(repo);

        String resultado = service.consultarLibro(0);
        assertEquals("Ingrese un ID válido", resultado);
    }

    @Test
    void testLibroNoEncontrado() {
        LibroRepository repo = mock(LibroRepository.class);
        when(repo.findById(99)).thenReturn(null);

        LibroService service = new LibroService(repo);
        String resultado = service.consultarLibro(99);

        assertEquals("Libro no encontrado", resultado);
    }

    @Test
    void testIdNulo() {
        LibroRepository repo = mock(LibroRepository.class);
        LibroService service = new LibroService(repo);

        String resultado = service.consultarLibro(null);
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}
