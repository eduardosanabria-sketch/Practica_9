package pruebas10;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TerricolaTest {

    @Test
    void testConstructorYMetodos() {
        Escenario e = new Escenario("Test");
        Posicion p = new Posicion(2, 2);
        String nombre = "Ripley";

        Terricola humano = new Terricola(nombre, e, p);

        assertEquals(nombre, humano.getNombre());
        assertSame(p, humano.getPosicion());
        assertEquals("Ripley destruido.", humano.destruir());
    }
}