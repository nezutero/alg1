package tp2;

import static tp2.Exe3.*;
import static org.junit.Assert.*;

import org.junit.Test;

public class Exe3Test {

	public static boolean estTrieeSubTab(int[] tab, int deb, int fin) {
		if (deb + 1 == fin)
			return true;
		else
			return tab[deb] <= tab[deb + 1] && estTrieeSubTab(tab, deb + 1, fin);
	}

	@Test
	public void selectionSortRecTest() {
		int[] tab = new int[1000];
		for (int i = 0; i < 1000; i++) {
			tab[i] = (i * 101) % 1000;
		}
		selectionSortRec(tab);
		assertTrue(estTrieeSubTab(tab, 0, tab.length));
	}

}
