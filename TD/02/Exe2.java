public class Exe2 {
    // On rappelle que pour faire des fonctions récursives sur des tableaux, on
    // écrit une fonction qui ne doit travailler que sur une section du tableau.
    public static int minSubTab(int[] tab, int deb, int fin) {
        if (fin - deb == 1) { // un élément
            return tab[deb];
        } else {
            int minReste = minSubTab(tab, deb + 1, fin);
            if (minReste < tab[deb]) {
                return minReste;
            } else {
                return tab[deb];
            }
        }
    }

    // Dans tout cet exercice, on considèrera que nos sous-tableaux sont délimités
    // par deb (inclus) et fin (exclus) tels que : 0 ≤ deb ≤ f in ≤ tab.length.
    // 1. Combien y a-t-il d’éléments dans un sous tableau commençant à l’indice deb
    // et finissant à fin ? -> Il y a fin - deb éléments dans ce tableau.

    // 2
    public static double sommeSubTab(double[] tab, int deb, int fin) {
        if (fin == deb) {
            return 0;
        }
        return tab[deb] + sommeSubTab(tab, deb + 1, fin);
    }

    // 3
    public static double sommeTab(double[] tab) {
        return sommeSubTab(tab, 0, tab.length);
    }

    // 4
    public static boolean estTrieSubTab(int[] tab, int deb, int fin) {
        if (fin - deb <= 1) { // 0 ou 1 élément dans le tab
            return true;
        }
        return tab[deb] <= tab[deb + 1] && estTrieSubTab(tab, deb + 1, fin);
    }

    public static boolean estTrieTab(int[] tab) {
        return estTrieSubTab(tab, 0, tab.length - 1);
    }

    // 5
    public static boolean estMiroirSubTab(int[] tab, int deb, int fin) {
        if (deb - fin <= 0) { // 0: si aucun élément, 1: si aucun ou 1 élément
            return true;
        }
        return tab[deb] == tab[fin - 1] && estMiroirSubTab(tab, deb + 1, fin - 1);
        // ou tab[fin] ici
    }

    public static boolean estMiroirTab(int[] tab) {
        return estMiroirSubTab(tab, 0, tab.length); // ou tab.length - 1 ici
    }

    // 6
    public static void remplaceSubTab(int[] tab, int deb, int fin, int n) {
        if (fin - deb > 0) { // Le tableau a au moins un élément
            remplaceSubTab(tab, deb + 1, fin, n);
            tab[deb] = n;
        }
    }

    public static void remplaceTab(int[] tab, int n) {
        remplaceSubTab(tab, 0, tab.length, n);
    }

    public static void main(String[] args) {
    }
}
