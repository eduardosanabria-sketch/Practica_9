package pruebas10;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;



public class EscenarioTest {

    @Test
    void testAgregarElemento() {
        Escenario e = new Escenario("Prueba de Agregado");

        e.agregarElemento(new Bomba(e, new Posicion(1, 1), 1));
        e.agregarElemento(new Roca(e, new Posicion(2, 2)));

        assertEquals(1, e.getBombas().size(), "Debe haber 1 bomba en la lista");
        assertTrue(e.toString().contains("R"), "El grid debe mostrar una Roca (R)");
        assertTrue(e.toString().contains("B"), "El grid debe mostrar una Bomba (B)");
    }

    @Test
    void testCargarConfiguracion() {
        Escenario e = new Escenario("Prueba de Carga");
        
        URL resourceUrl = getClass().getClassLoader().getResource("config_prueba.txt");
        assertNotNull(resourceUrl, "No se pudo encontrar el archivo 'config_prueba.txt'. Asegúrate de que esté en 'src/test/resources'.");
        
        File configFile = new File(resourceUrl.getFile());
        String rutaAbsoluta = configFile.getAbsolutePath();

        e.cargarConfiguracion(rutaAbsoluta);

        String estado = e.toString();
        assertEquals(1, e.getBombas().size(), "Debe cargarse 1 bomba");
        assertTrue(estado.contains("R"), "Debe cargarse la Roca");
        assertTrue(estado.contains("E"), "Debe cargarse el Extraterrestre");
    }

    @Test
    void testDestruirElementos() {
        Escenario e = new Escenario("Prueba de Destrucción");
        
        e.agregarElemento(new Terricola("Ripley", e, new Posicion(0, 0)));
        e.agregarElemento(new Roca(e, new Posicion(9, 9)));
        e.agregarElemento(new Extraterrestre("Alien", e, new Posicion(5, 5)));
        e.agregarElemento(new Roca(e, new Posicion(5, 6)));
        
        Bomba b = new Bomba(e, new Posicion(4, 5), 1);
        e.agregarElemento(b);

        b.detonar(); 

        String estadoFinal = e.toString();
        
        assertTrue(estadoFinal.contains("T"), "Ripley (T) debe sobrevivir");
        assertTrue(estadoFinal.contains("R"), "Las Rocas (R) deben sobrevivir");
        assertFalse(estadoFinal.contains("E"), "El Alien (E) debió ser destruido");
        assertFalse(estadoFinal.contains("B"), "La Bomba (B) debió destruirse a sí misma");
    }

    @Test
    void testGetBombas() {
        Escenario e = new Escenario("Prueba de GetBombas");

        assertEquals(0, e.getBombas().size(), "El escenario debe empezar sin bombas");

        e.agregarElemento(new Bomba(e, new Posicion(1, 1), 1));
        assertEquals(1, e.getBombas().size(), "Debe haber 1 bomba");

        e.agregarElemento(new Roca(e, new Posicion(2, 2)));
        assertEquals(1, e.getBombas().size(), "Agregar una Roca no debe afectar la lista de bombas");
        
        e.agregarElemento(new Bomba(e, new Posicion(3, 3), 1));
        assertEquals(2, e.getBombas().size(), "Debe haber 2 bombas");
    }

    @Test
    void testGuardarConfiguracion() throws IOException {
        Escenario e = new Escenario("Prueba de Guardado");
        e.agregarElemento(new Roca(e, new Posicion(9, 9)));
        e.agregarElemento(new Terricola("Ripley", e, new Posicion(1, 2)));

        File archivoSalida = null;
        try {
            archivoSalida = File.createTempFile("config_guardado", ".txt");
            String rutaTemporal = archivoSalida.getAbsolutePath();

            e.guardarConfiguracion(rutaTemporal);

            List<String> lineas = Files.readAllLines(archivoSalida.toPath());
            
            assertEquals(2, lineas.size(), "El archivo debe tener 2 líneas");

            Set<String> setDeLineas = lineas.stream().collect(Collectors.toSet());
            assertTrue(setDeLineas.contains("Roca 9 9"), "El archivo debe contener la Roca");
            assertTrue(setDeLineas.contains("Terricola 1 2"), "El archivo debe contener al Terricola");

        } finally {
            if (archivoSalida != null) {
                archivoSalida.delete();
            }
        }
    }

    @Test
    void testToString() {
        Escenario e = new Escenario("Prueba de ToString");

        long estrellasVacias = e.toString().chars().filter(c -> c == '*').count();
        assertEquals(100, estrellasVacias, "Un escenario vacío de 10x10 debe tener 100 asteriscos");

        e.agregarElemento(new Roca(e, new Posicion(0, 1)));
        e.agregarElemento(new Terricola("T", e, new Posicion(0, 2)));

        String estado = e.toString();
        long estrellasAhora = estado.chars().filter(c -> c == '*').count();

        assertEquals(98, estrellasAhora, "Debe haber 98 asteriscos después de agregar 2 elementos");
        assertTrue(estado.contains("R"), "El grid debe mostrar la Roca (R)");
        assertTrue(estado.contains("T"), "El grid debe mostrar al Terricola (T)");
    }
}