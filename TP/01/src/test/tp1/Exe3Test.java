package tp1;

import static org.junit.Assert.*;

import org.junit.Test;
import static tp1.Exe3.*;

public class Exe3Test {

    @Test
    public void fibonacciTest() {
        int[] fiboRes = { 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144 };
        for (int i = 0; i < fiboRes.length; i++) {
            assertEquals(fiboRes[i], fibonacci(i));
        }
    }
}