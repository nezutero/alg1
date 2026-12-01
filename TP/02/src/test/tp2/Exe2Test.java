package tp2;

import static tp2.Exe2.*;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class Exe2Test {
	int taille = 12345;

	int[] tabMiroir;
	int[] tabPasMiroir;

	@Before
	public void initialize() {
		tabMiroir = createTabMiroir(taille);
		tabPasMiroir = createTabPasMiroir(taille);
	}

	public int[] createTabMiroir(int taille) {
		int[] tabMiroir = new int[taille];
		for (int i = 0; i < taille / 2 + 1; i++) {
			tabMiroir[i] = (i * 101) % 1000;
			tabMiroir[tabMiroir.length - i - 1] = (i * 101) % 1000;
		}
		return tabMiroir;
	}

	public int[] createTabPasMiroir(int taille) {
		int[] tabPasMiroir = new int[taille];
		for (int i = 0; i < taille; i++) {
			tabPasMiroir[i] = (i * 101) % 1000;
		}
		return tabPasMiroir;
	}

	@Test
	public void estMiroirTest() {
		int[] tab = { 1, 2, 3, 4, 5, 2, 1 };
		assertFalse(estMiroirTab(tab));
		int[] tab2 = { 1, 2, 3, 4, 3, 2, 1 };
		assertTrue(estMiroirTab(tab2));

		int[] tabMiroir = createTabMiroir(100);
		int[] tabPasMiroir = createTabPasMiroir(100);
		assertTrue(estMiroirTab(tabMiroir));
		assertFalse(estMiroirTab(tabPasMiroir));
	}

	@Test
	public void estMiroirV2Test() {
		int[] tab = { 1, 2, 3, 4, 5, 2, 1 };
		assertFalse(estMiroirTabV2(tab));
		int[] tab2 = { 1, 2, 3, 4, 3, 2, 1 };
		assertTrue(estMiroirTabV2(tab2));

		int[] tabMiroir = createTabMiroir(100);
		int[] tabPasMiroir = createTabPasMiroir(100);
		assertTrue(estMiroirTabV2(tabMiroir));
		assertFalse(estMiroirTabV2(tabPasMiroir));
	}

	@Test(timeout = 1000)
	public void estMiroirV2TestComplexite() {
		estMiroirTabV2(tabMiroir);
		estMiroirTabV2(tabPasMiroir);
	}

	@Test(timeout = 1000)
	public void estMiroirTestComplexite() {
		estMiroirTab(tabMiroir);
		estMiroirTab(tabPasMiroir);
	}

}
