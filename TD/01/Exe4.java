public class Exe4 {
    public static int uN(int n) {
        if (n == 0) {
            return 8;
        }
        return 2 * uN(n - 1) - 3;
    }

    public static int vN(int n) {
        if (n == 0) {
            return -3;
        }
        return 2 + vN(n - 1);
    }

    public static int wN(int n) {
        if (n == 0) {
            return 9;
        } else if (n == 1) {
            return 4;
        } else {
            return 3 * wN(n - 1) + wN(n - 2) + 5;
        }
    }

    public static int xN(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 2) {
            return 5;
        } else if (n == 1) {
            return 4;
        } else {
            return 3 * wN(n - 1) + wN(n - 2) + 5;
        }
    }

    public static int yN(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 2;
        } else {
            return 3 * yN(n - 1) - yN(n - 2);
        }
    }

    public static void main(String[] args) {
    }
}
