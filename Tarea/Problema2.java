import java.util.Scanner;

public class Problema2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] v1 = new int[4];
        int[] v2 = new int[4];
        int[] suma = new int[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Vector1: ");
            v1[i] = sc.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            System.out.print("Vector2: ");
            v2[i] = sc.nextInt();
        }

        for (int i = 0; i < 4; i++) {
            suma[i] = v1[i] + v2[i];
        }

        for (int i = 0; i < 4; i++) {
            System.out.println("Resultado: " + suma[i]);
        }
    }
}