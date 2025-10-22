package pruebas10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ElementoTest {

    @Test
    void testConstructorYGetPosicion() {      
        Escenario e = new Escenario("Test");
        Posicion p = new Posicion(3, 4);
        Elemento el = new Elemento(p, e);    
        assertSame(p, el.getPosicion());
        assertSame(e, el.escenario);
    }

    @Test
    void testSetPosicion() {
        Escenario e = new Escenario("Test");
        Posicion p1 = new Posicion(1, 1);
        Elemento el = new Elemento(p1, e);
        Posicion p2 = new Posicion(5, 5);
        el.setPosicion(p2);      
        assertSame(p2, el.getPosicion());
        assertNotSame(p1, el.getPosicion());
    }
}