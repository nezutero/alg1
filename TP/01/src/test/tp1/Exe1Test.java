package tp1;

import static org.junit.Assert.*;

import org.junit.Test;
import static tp1.Exe1.*;

public class Exe1Test {
	public static int uNIteratif(int n) {
		int uN = 5;
		for (int i = 0; i < n; i++) {
			uN = 4 * uN + 2;
		}
		return uN;
	}

	@Test
	public void uNIteratifTest() {
		assertEquals(5, uNIteratif(0));
		assertEquals(22, uNIteratif(1));
		assertEquals(90, uNIteratif(2));
		assertEquals(362, uNIteratif(3));
		assertEquals(1450, uNIteratif(4));
		assertEquals(5802, uNIteratif(5));
	}

	@Test
	public void uNRecursifTest() {
		for (int i = 0; i < 100; i++) {
			assertEquals(uNIteratif(i), uNRecursif(i));
		}
	}

}
