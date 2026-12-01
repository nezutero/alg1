package tp1;

import static org.junit.Assert.*;

import org.junit.Test;
import static tp1.Exe4.*;

public class Exe4Test {

        @Test
        public void syracuseProchainTermeTest() {
                assertEquals(4, syracuseProchainTerme(1));
                assertEquals(1, syracuseProchainTerme(2));
                assertEquals(10, syracuseProchainTerme(3));
                assertEquals(2, syracuseProchainTerme(4));
                assertEquals(21, syracuseProchainTerme(42));
                assertEquals(64, syracuseProchainTerme(21));
        }

        @Test
        public void syracuseTempsDeVolTest() {
                assertEquals(0, tempsDeVol(1));
                assertEquals(1, tempsDeVol(2));
                assertEquals(7, tempsDeVol(3));
                assertEquals(2, tempsDeVol(4));
                assertEquals(8, tempsDeVol(42));
                assertEquals(29, tempsDeVol(43));
                assertEquals(231, tempsDeVol(77671));
        }

        @Test
        public void syracuseAltitudeMaxTest() {
                assertEquals(1, altitudeMax(1));
                assertEquals(2, altitudeMax(2));
                assertEquals(16, altitudeMax(3));
                assertEquals(4, altitudeMax(4));
                assertEquals(64, altitudeMax(42));
                assertEquals(196, altitudeMax(43));
                assertEquals(1570824736, altitudeMax(77671));
        }
}