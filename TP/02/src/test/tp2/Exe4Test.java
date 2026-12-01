package tp2;

import static tp2.Exe4.*;
import static org.junit.Assert.*;

import org.junit.Test;

public class Exe4Test {

	public static int fact(int n) {
		int res = 1;
		for (int i = 1; i <= n; i++) {
			res *= i;
		}
		return res;
	}

	public static int fibo(int n) {
		if (n == 0)
			return 0;
		int prec = 0;
		int current = 1;
		for (int i = 2; i <= n; i++) {
			int suivant = current + prec;
			prec = current;
			current = suivant; // = fibo(i)
		}
		return current;
	}

	@Test
	public void factoTailRecTest() {
		for (int i = 0; i < 1000; i++) {
			assertEquals(fact(i), factorielleRecTerm(i));
		}
	}

	@Test(timeout = 1000)
	public void fiboOneCallTest() {
		for (int i = 0; i < 1000; i++) {
			assertEquals(fibo(i), fiboOneCall(i));
		}
	}

	@Test(timeout = 1000)
	public void fiboTailRecTest() {
		for (int i = 0; i < 1000; i++) {
			assertEquals(fibo(i), fiboRecTerm(i));
		}
	}

}
