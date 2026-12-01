package tp1;

import static org.junit.Assert.*;

import org.junit.Test;
import static tp1.Exe2.*;

public class Exe2Test {

    @Test
    public void multiplierParPositifRecTest() {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                assertEquals(i * j, multiplierParPositifRec(i, j));
                assertEquals(-i * j, multiplierParPositifRec(-i, j));
            }
        }
    }

    @Test
    public void multiplierTest() {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                assertEquals(i * j, multiplier(i, j));
                assertEquals(-i * j, multiplier(-i, j));
                assertEquals(-i * j, multiplier(i, -j));
                assertEquals(i * j, multiplier(-i, -j));
            }
        }
    }

    @Test
    public void multiplierRecTest() {
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                assertEquals(i * j, multiplierRec(i, j));
                assertEquals(-i * j, multiplierRec(-i, j));
                assertEquals(-i * j, multiplierRec(i, -j));
                assertEquals(i * j, multiplierRec(-i, -j));
            }
        }
    }

    @Test
    public void diviserRecTest() {
        for (int i = 0; i < 150; i++) {
            for (int j = 1; j < 15; j++) {
                assertEquals(i / j, diviserRec(i, j));
            }
        }
    }

    @Test
    public void moduloRecTest() {
        for (int i = 0; i < 150; i++) {
            for (int j = 1; j < 15; j++) {
                assertEquals(i % j, moduloRec(i, j));
            }
        }
    }

}