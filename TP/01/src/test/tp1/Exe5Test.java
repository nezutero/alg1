package tp1;

import static org.junit.Assert.*;

import org.junit.Test;
import static tp1.Exe5.*;

public class Exe5Test {

    @Test
    public void rugbyTest() {
        int[] rugbyRes = { 1, 0, 0, 1, 0, 1, 1, 1, 2, 1, 3, 3, 3, 6, 5, 8, 10, 11, 17, 18 };
        for (int i = 0; i < rugbyRes.length; i++) {
            assertEquals(rugbyRes[i], rugby(i));
        }
    }
}