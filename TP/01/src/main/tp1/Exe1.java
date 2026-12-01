package tp1;

public class Exe1 {

    /**
     * Fonction récursive calculant u_n
     * 
     * u_0 = 5
     * u_n = 4 * u_{n-1} + 2 si n > 0
     * 
     * @param n un entier positif ou nul
     * @return u_n
     */
    public static int uNRecursif(int n) {
        if (n <= 0) {
            return 5;
        }
        return 4 * uNRecursif(n - 1) + 2;
    }

    public static void main(String[] args) {
        uNRecursif(10);
    }
}
