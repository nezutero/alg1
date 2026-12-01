package tp2;

import static tp2.Exe1.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class Exe1Test {
	int tailleMoyen = 100;
	int[] tabMoyen;
	int[] tabMoyenReverse;

	@Before
	public void initialize() {
		tabMoyen = new int[tailleMoyen];
		for (int i = 0; i < tailleMoyen; i++) {
			tabMoyen[i] = i;
		}
		tabMoyenReverse = new int[tailleMoyen];
		for (int i = 0; i < tailleMoyen; i++) {
			tabMoyenReverse[i] = tailleMoyen - 1 - i;
		}
	}

	@Test
	public void produitSubTabTest() {
		int[] tab = { 2, 5, 8, 1, -3, 4, -15, 4, 8 };
		assertEquals(80, produitSubTab(tab, 0, 4));
		assertEquals(-12, produitSubTab(tab, 3, 6));
	}

	@Test
	public void produitTabTest() {
		int[] tab = { 2, 5, 8, 1, -3, 4, -15, 4, 8 };
		assertEquals(460800, produitTab(tab));
	}

	@Test
	public void indiceMinSubTabTest() {
		int[] tab = { 2, 5, 8, 1, -3, 4, -15, 4, 8 };
		assertEquals(3, indiceMinSubTab(tab, 0, 4));
		assertEquals(4, indiceMinSubTab(tab, 3, 6));
	}

	@Test(timeout = 1000)
	public void indiceMinSubTabTestComplexite() {
		indiceMinSubTab(tabMoyen, 0, tabMoyen.length);
		indiceMinSubTab(tabMoyenReverse, 0, tabMoyenReverse.length);
	}

}
