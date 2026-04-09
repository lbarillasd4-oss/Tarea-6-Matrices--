import java.util.Scanner;

public class Problema1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[8];

        int sumaTotal = 0;
        int suma36 = 0;
        int mayor50 = 0;

        for (int i = 0; i < v.length; i++) {
            System.out.print("Ingrese valor: ");
            v[i] = sc.nextInt();

            sumaTotal += v[i];

            if (v[i] > 36) suma36 += v[i];
            if (v[i] > 50) mayor50++;
        }

        System.out.println("Suma total: " + sumaTotal);
        System.out.println("Suma >36: " + suma36);
        System.out.println("Cantidad >50: " + mayor50);
    }
}