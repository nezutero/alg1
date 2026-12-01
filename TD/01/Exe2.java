public class Exe2 {
    public static String chaineEnumerantEntiers(int n) {
        if (n <= 1) {
            return "1";
        }
        return chaineEnumerantEntiers(n - 1) + n;
    }

    public static void main(String[] args) {
        System.out.println(chaineEnumerantEntiers(12));
    }
}
