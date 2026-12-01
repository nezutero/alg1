package tp1;

public class Exe2 {
    /*
     * Dans cet exercice, il est interdit d'utiliser * / et %.
     */

    public static void main(String[] args) {
        // TODO : tester manuellement vos fonctions ici.
    }

    /**
     * Mutiplie deux nombres
     * 
     * @param a un entier
     * @param n un entier positif ou nul
     * @return a * n
     */
    public static int multiplierParPositifRec(int a, int n) {
        if (n == 0) {
            return 0;
        } // a * n = a + a + ... + a(n) = a + a + ... + a(n - 1) + a(n)

        return multiplierParPositifRec(a, n - 1) + a;
    }

    /**
     * Mutiplie deux nombres
     * Utilisez la fonction multiplierParPositifRec
     * 
     * @param a un entier
     * @param b un entier
     * @return a * b
     */
    public static int multiplier(int a, int b) {
        if (b < 0) {
            return -multiplierParPositifRec(a, -b);
        }
        return multiplierParPositifRec(a, b);
    }

    /**
     * Mutiplie deux nombres
     * Ne pas utilisez la fonction multiplierParPositifRec.
     * 
     * @param a un entier
     * @param b un entier
     * @return a * b
     */
    public static int multiplierRec(int a, int b) {
        if (b == 0) {
            return 0;
        }
        if (b > 0) {
            return multiplierRec(a, b - 1) + a;
        }
        return multiplierRec(a, b + 1) - a;
    }

    /**
     * Calcule le quotient de la division entiere de a par b
     * 
     * @param a un entier positif ou nul
     * @param b un entier strictement positif
     * @return a / b
     */
    public static int diviserRec(int a, int b) {
        if (a < b) {
            return 0;
        }
        return 1 + diviserRec(a - b, b);
    }

    /**
     * Calcule le reste de la division entiere de a par b
     * 
     * @param a un entier positif ou nul
     * @param b un entier strictement positif
     * @return a % b
     */
    public static int moduloRec(int a, int b) {
        if (a - b == 0) {
            return 0;
        }
        if (a - b < 0) {
            return a;
        }
        return moduloRec(a - b, b);
    }

}
