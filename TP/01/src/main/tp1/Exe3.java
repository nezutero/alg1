package tp1;

public class Exe3 {

    /**
     * Calcule la valeur de la suite de Fibonacci à l'indice n
     * 
     * @param n un entier positif ou nul
     * @return f_n
     */
    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        } // Un = Un-2 + Un-1
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 2) + fibonacci(n - 1);
    }

    public static void printFib(int n){
        for (int i = n; i >= 0; i--) {
            System.out.println(fibonacci(i));
        }
    }

    public static void main(String[] args) {
        printFib(46);
    }
}
