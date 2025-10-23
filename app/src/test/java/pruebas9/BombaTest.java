package pruebas9;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BombaTest {

    @Test
    void testBombaDetonarLogicaDeMain() {
        Escenario e = new Escenario("Nostromo");
        
        Terricola ripley = new Terricola("Ripley", e, new Posicion(3, 2));
        Extraterrestre alien = new Extraterrestre("Alien", e, new Posicion(3, 5));
        Roca roca = new Roca(e, new Posicion(4, 3)); 
        Bomba b = new Bomba(e, new Posicion(4, 4), 1); 
        e.agregarElemento(ripley);
        e.agregarElemento(alien);
        e.agregarElemento(roca);
        e.agregarElemento(b);
        assertNotNull(e.campoDeBatalla[3][2]); 
        assertNotNull(e.campoDeBatalla[3][5]);   
        assertNotNull(e.campoDeBatalla[4][3]);     
        assertNotNull(e.campoDeBatalla[4][4]);    
        b.detonar();
        assertNotNull(e.campoDeBatalla[4][3] );    
        assertNotNull(e.campoDeBatalla[3][2]);
        assertNull(e.campoDeBatalla[3][5]);
        assertNotNull(e.campoDeBatalla[4][4]);
    }
}