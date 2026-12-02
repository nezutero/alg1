public class Exe5 {
    public static int binom(int k, int n) {
        if (n == 0) {
            return 1;
        } else if (k == n) {
            return 1;
        } else {
            return binom(k - 1, n - 1) + binom(k, n - 1);
        }
    }

    public static void main(String[] args) {
    }
}
