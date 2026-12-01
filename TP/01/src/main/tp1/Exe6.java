package tp1;

public class Exe6 {
    // 1. (DEFI) Est-ce que cette fonction termine toujours pour m ≥ 0 et n ≥ 0 ?
    // Justifiez proprement votre réponse.
    // -> Oui, la fonction d'Ackermann termine pour tous les entiers naturels `m`
    // et `n`. Si m = 0, la fonction renvoie directement n+1. Sinon, à chaque
    // appel récursif, soit `m` diminue strictement, soit `m` reste constant et
    // `n` diminue strictement. Ainsi, le couple (m,n) décroît strictement selon
    // l'ordre lexicographique sur N^2. Cet ordre ne possède pas de suite infinie
    // strictement décroissante. Par conséquent, la fonction termine toujours.

    // 2. Créer une nouvelle classe Ex6.java contenant une fonction main.
    // -> Fait.

    // 3. Codez la fonction d’Ackermann dans ce nouveau fichier.
    // Testez la fonction pour des petites valeurs. Que constatez-vous ?
    // -> On constate que la fonction d'Ackermann croît extrêmement rapidement,
    // même pour de petites valeurs de`m` et `n`. Le nombre d'appels récursifs
    // devient très important, ce qui entraîne un temps d'exécution considérable
    // et peut provoquer un dépassement de la capacité de la pile d'appels
    // (StackOverflowError). Les résultats peuvent également dépasser
    // la capacité du type int.

    // 4. Cherchez sur internet une formule pour A(4,n).
    // -> A(4,n) = 2^^2(n+3) - 3
    // L'opération ^^ correspond à la tétration, c'est-à-dire une tour
    // de puissances composée de n+3 occurrences du nombre 2.
    
    public static void main(String[] args) {
        System.out.println(fnAckermann(4, 2));
    }

    public static int fnAckermann(int m, int n) {
        if (m == 0) {
            return n + 1;
        }
        if (m > 0 && n == 0) {
            return fnAckermann(m - 1, 1);
        }
        // m > 0 et n > 0
        return fnAckermann(m - 1, fnAckermann(m, n - 1));
    }
}
