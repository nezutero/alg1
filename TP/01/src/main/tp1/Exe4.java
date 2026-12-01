package tp1;

import static java.lang.Math.max;

public class Exe4 {

    public static void main(String[] args) {
        System.out.println(tempsDeVol(1));
    }

    /**
     * Calcule le prochain terme de la suite de Syracuse
     * 
     * @param sN un entier strictement positif représentant la valeur actuelle de la
     *           suite
     * @return sN / 2 si sN est pair et 3 sN + 1 si sN est impair
     */
    public static int syracuseProchainTerme(int sN) {
        if (sN % 2 == 0) {
            return sN / 2;
        }
        return 3 * sN + 1;
    }

    /**
     * Calcule le nombre d'itérations nécessaire pour que la suite de Syracusse
     * atteigne le nombre 1 avec comme terme initial start
     * 
     * @param start un entier strictement positif correspondant à la valeur de
     *              départ de la suite de Syracuse (s_0 = start)
     * @return le premier n tel que s_n == 1
     */
    public static int tempsDeVol(int start) {
        if (start == 1) {
            return 0;
        }
        return 1 + tempsDeVol(syracuseProchainTerme(start));
    }

    /**
     * Calcule la valeur maximal qu'atteind la suite s_n avec s_0 = start avant
     * d'arriver à 1.
     * 
     * @param start un entier strictement positif correspondant à la valeur de
     *              départ de la suite de Syracuse (s_0 = start)
     * @return max(s_0,...,s_n) quand n est le premier terme tel que s_n = 1
     */
    public static int altitudeMax(int start) {
        if (start == 1) {
            return 1;
        }
        return Math.max(start, altitudeMax(syracuseProchainTerme(start)));
    }
}
