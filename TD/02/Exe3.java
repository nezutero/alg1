public class Exe3 {
    public static boolean estPermutationCirculaire(int[] tab, int i, int c) {
        if (i == 0 && c > 0) {
            return c == tab.length;
        }
        return estPermutationCirculaire(tab, tab[i], c + 1);
    }

    public static boolean estPermutationCirculaireSimple(int[] tab) {
        return estPermutationCirculaire(tab, 0, 0);
    }

    public static void main(String[] args) {
    }
}
