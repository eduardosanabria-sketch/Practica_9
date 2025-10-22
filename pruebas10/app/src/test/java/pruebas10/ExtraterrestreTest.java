package pruebas10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExtraterrestreTest {

    @Test
    void testConstructorYMetodos() {
        Escenario e = new Escenario("Test");
        Posicion p = new Posicion(1, 1);
        String nombre = "Xenomorfo";

        Extraterrestre alien = new Extraterrestre(nombre, e, p);

        assertEquals(nombre, alien.getNombre());
        assertSame(p, alien.getPosicion());
        assertEquals("Xenomorfo destruido.", alien.destruir());
    }
}