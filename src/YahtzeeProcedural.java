import java.util.Random;
import java.util.Scanner;

public class YahtzeeProcedural {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[] des = new int[5];

        // 1er lancer : tirage initial des 5 dés
        for (int i = 0; i < des.length; i++) {
            des[i] = random.nextInt(6) + 1;
        }

        int lancers = 1;
        boolean continuer = true;

        // Boucle de relances (3 lancers max)
        while (lancers < 3 && continuer) {
            System.out.println("\n Lancer " + lancers + " / 3");
            for (int i = 0; i < des.length; i++) {
                System.out.println("Dé " + (i + 1) + " : " + des[i]);
            }

            System.out.print("Entrez les positions des dés à relancer (ex: 1 3 5) ou 0 pour garder : ");
            String saisie = scanner.nextLine().trim();

            if (saisie.equals("0") || saisie.isEmpty()) {
                continuer = false;
            } else {
                String[] positions = saisie.split("\\s+");
                for (String posStr : positions) {
                    try {
                        int pos = Integer.parseInt(posStr);
                        if (pos >= 1 && pos <= 5) {
                            des[pos - 1] = random.nextInt(6) + 1;
                        }
                    } catch (NumberFormatException e) {
                        // Saisie non numérique ignorée
                    }
                }
                lancers++;
            }
        }

        System.out.println("\n--- Tirage final ---");
        for (int i = 0; i < des.length; i++) {
            System.out.println("Dé " + (i + 1) + " : " + des[i]);
        }
    }
}
