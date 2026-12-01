package tp1;

public class Exe5 {

    public static void main(String[] args) {
        printScoreWays();
    }

    /**
     * Calcule le nombre de manières possible pour obtenir un certain score au
     * rugby.
     * 
     * @param score un entier positif ou nul représentant le score à obtenir
     * @return le nombre de manières d'obtenir ce score
     * 
     *         Exemple :
     *         Pour obtenir un score de 13, on peut faire :
     *         _ drop (3) -> drop (3) -> essai transformé (7)
     *         _ drop (3) -> essai transformé (7) -> drop (3)
     *         _ essai transformé (7) -> drop (3) -> drop (3)
     *         _ drop (3) -> essai non transformé (5) -> essai non transformé (5)
     *         _ essai non transformé (5) -> drop (3) -> essai non transformé (5)
     *         _ essai non transformé (5) -> essai non transformé (5) -> drop (3)
     */
    public static int rugby(int score) {
        if (score < 0) { // 13
            return 0;
        }
        if (score == 0) {
            return 1;
        }
        return rugby(score - 3) + rugby(score - 5) + rugby(score - 7);
    }

    public static void printScoreWays(){
        for (int i = 0; i < 20; i++) {
            System.out.println(rugby(i));
        }
    }

    /**
     * Affiche toutes les manières possible pour obtenir un certain score au rugby.
     * 
     * @param score un entier positif représentant le score à obtenir
     */
    public static void afficheRugby(int score) {
        // TODO
    }
}
