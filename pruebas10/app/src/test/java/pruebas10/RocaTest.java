package pruebas10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RocaTest {

    @Test
    void testConstructorYGetPosicion() {
        Escenario e = new Escenario("Test");
        Posicion p = new Posicion(3, 3);

        Roca roca = new Roca(e, p);

        assertSame(p, roca.getPosicion());
        assertSame(e, roca.escenario);
    }
}
