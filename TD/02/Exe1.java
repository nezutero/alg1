public class Exe1 {
    public static int nbChiffresImpairs(int n) {
        if (n == 0) {
            return 0;
        }
        if (n % 2 != 0) {
            return 1 + nbChiffresImpairs(n / 10);
        }
        return nbChiffresImpairs(n / 10);
    }

    public static double sommeSubTab(double[] tab, int deb, int fin) {
        if (deb == fin) {
            return 0;
        }
        return tab[deb] + sommeSubTab(tab, deb + 1, fin);
    }

    public static double sommeTab(double[] tab) {
        return sommeSubTab(tab, 0, tab.length);
    }

    public static void main(String[] args) {
        System.out.println(nbChiffresImpairs(87613));
    }
}
