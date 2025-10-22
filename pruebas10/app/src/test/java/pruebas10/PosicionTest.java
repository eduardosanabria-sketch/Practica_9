package pruebas10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PosicionTest {

    @Test
    void testConstructorYGetters() {
        Posicion p = new Posicion(10, 20);

        assertEquals(10, p.getRenglon());
        assertEquals(20, p.getColumna());
    }
}