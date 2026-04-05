import com.PruebasSoftware.ClienteRepository;
import com.PruebasSoftware.ClienteService;
import com.PruebasSoftware.Cliente;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ClienteServiceTest {

    @Test
    void testConsultaExitosa() {
        ClienteRepository repo = mock(ClienteRepository.class);
        Cliente cliente = new Cliente(1, "Luis Arce", "luis@gmail.com", true);
        when(repo.findById(1)).thenReturn(cliente);

        ClienteService service = new ClienteService(repo);
        String resultado = service.consultarCliente(1);

        assertEquals("Luis Arce - luis@gmail.com", resultado);
    }

    @Test
    void testIdInvalido() {
        ClienteRepository repo = mock(ClienteRepository.class);
        ClienteService service = new ClienteService(repo);

        String resultado = service.consultarCliente(0);
        assertEquals("Ingrese un ID correcto", resultado);
    }

    @Test
    void testClienteNoRegistrado() {
        ClienteRepository repo = mock(ClienteRepository.class);
        when(repo.findById(99)).thenReturn(null);

        ClienteService service = new ClienteService(repo);
        String resultado = service.consultarCliente(99);

        assertEquals("Cliente no registrado", resultado);
    }

    @Test
    void testClienteInactivo() {
        ClienteRepository repo = mock(ClienteRepository.class);
        Cliente cliente = new Cliente(2, "Juan Pérez", "juan@gmail.com", false);
        when(repo.findById(2)).thenReturn(cliente);

        ClienteService service = new ClienteService(repo);
        String resultado = service.consultarCliente(2);

        assertEquals("Cliente inactivo", resultado);
    }

    @Test
    void testIdNulo() {
        ClienteRepository repo = mock(ClienteRepository.class);
        ClienteService service = new ClienteService(repo);

        String resultado = service.consultarCliente(null);
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
}