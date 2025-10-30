package sebas.lab.testing;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    // Test 1: Happy path
    @Test
    public void testGetUserName_usuarioExiste() {
        UserRepository repo = mock(UserRepository.class);
        UserService service = new UserService(repo);

        when(repo.findById("123")).thenReturn(new User("123", "Juan"));

        String nombre = service.getUserName("123");
        assertEquals("Juan", nombre);
        verify(repo, times(1)).findById("123");
    }

    // Test 2: Usuario no existe
    @Test
    public void testGetUserName_usuarioNoExiste_lanzaExcepcionConMensaje() {
        UserRepository repo = mock(UserRepository.class);
        UserService service = new UserService(repo);

        when(repo.findById("999")).thenReturn(null);

        try {
            service.getUserName("999");
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            assertEquals("User not found", ex.getMessage());
        }
        verify(repo, times(1)).findById("999");
    }
}
