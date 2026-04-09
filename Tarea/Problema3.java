import java.util.Scanner;

public class Problema3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sumaA = 0, sumaB = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Curso A: ");
            sumaA += sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            System.out.print("Curso B: ");
            sumaB += sc.nextInt();
        }

        double promA = sumaA / 5.0;
        double promB = sumaB / 5.0;

        if (promA > promB)
            System.out.println("Mayor promedio: Curso A");
        else
            System.out.println("Mayor promedio: Curso B");
    }
}