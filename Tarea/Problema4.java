import java.util.Scanner;

public class Problema4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];

        for (int i = 0; i < v.length; i++) {
            System.out.print("Ingrese: ");
            v[i] = sc.nextInt();
        }

        boolean ordenado = true;

        for (int i = 0; i < v.length - 1; i++) {
            if (v[i] > v[i + 1]) {
                ordenado = false;
                break;
            }
        }

        System.out.println(ordenado ? "Ordenado" : "No ordenado");
    }
}