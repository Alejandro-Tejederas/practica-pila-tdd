package dam.ed;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PilaTest {
    @Test
    void testApilarIncrementaTamano() {
        Pila pila = new Pila(10); // Creamos una pila con límite 10
        pila.apilar("Elemento 1");
        pila.apilar("Elemento 2");
        assertEquals(2, pila.getTamaño());

        pila.apilar("Elemento 3");
        assertEquals(3, pila.getTamaño());
    }
}