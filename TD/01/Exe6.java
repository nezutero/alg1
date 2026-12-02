public class Exe6 {
    public static int nombreSommes(int n, int m) {
        if (n == 0) {
            return 1;
        } else if (m == 0) {
            return 0;
        } else {
            return nombreSommes(n - m, n) + nombreSommes(n, m - 1);
        }
    }

    public static void main(String[] args) {
    }
}
