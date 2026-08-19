import java.util.Random;

public class YahtzeeProcedural {
    public static void main(String[] args) {
        Random random = new Random();
        int[] des = new int[5];

        // Tirage des 5 dés
        for (int i = 0; i < des.length; i++) {
            des[i] = random.nextInt(6) + 1;
        }

        // Affichage des dés
        System.out.println("Tirage des dés :");
        for (int i = 0; i < des.length; i++) {
            System.out.println("Dé " + (i + 1) + " : " + des[i]);
        }
    }
}

