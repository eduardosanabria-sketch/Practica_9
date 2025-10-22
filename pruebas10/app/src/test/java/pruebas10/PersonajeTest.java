package pruebas10;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonajeTest {

    @Test
    void testConstructorYGetters() {
        Escenario e = new Escenario("Test");
        Posicion p = new Posicion(7, 8);
        String nombre = "Zim";

        Terricola pers = new Terricola(nombre, e, p);

        assertEquals(nombre, pers.getNombre());
        assertSame(p, pers.getPosicion());
        assertSame(e, pers.escenario);
    }
}