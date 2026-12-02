public class Exe3 {
    // Version 1
    public static boolean estPermutationCirculaire(int[] tab, int i, int c) {
        if (i == 0 && c > 0) {
            return c == tab.length;
        }
        return estPermutationCirculaire(tab, tab[i], c + 1);
    }

    public static boolean estPermutationCirculaireSimple(int[] tab) {
        return estPermutationCirculaire(tab, 0, 0);
    }

    // Version 2
    public static int etapeAvant0(int[] tab, int i) {
        if (i == 0) {
            return 0;
        } else {
            return 1 + etapeAvant0(tab, tab[i]);
        }
    }

    public static boolean estCirculaire(int[] tab) {
        return etapeAvant0(tab, tab[0]) == tab.length - 1;
    }

    public static void main(String[] args) {
    }
}
