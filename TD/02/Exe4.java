public class Exe4 {

    public static int mod(int i, int n) {
        int res = i % n;
        if (res < 0) {
            res += n;
        }
        return res;
    }

    public static double descenteBille(double[] tab, int i) {
        int gauche = mod(i - 1, tab.length);
        int droite = mod(i + 1, tab.length);

        if (tab[i] <= tab[gauche] && tab[i] <= tab[droite]) {
            return tab[i];
        }

        if (tab[gauche] <= tab[droite]) {
            return descenteBille(tab, gauche);
        }

        return descenteBille(tab, droite);
    }

    public static void main(String[] args) {
    }
}
