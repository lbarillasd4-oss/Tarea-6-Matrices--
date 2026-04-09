import java.util.Scanner;

public class PruebaVector1 {

    private Scanner teclado;
    private int[] sueldos;

    public void cargar() {
        teclado = new Scanner(System.in);
        sueldos = new int[5];

        for (int i = 0; i < sueldos.length; i++) {
            System.out.print("Ingrese valor [" + i + "]: ");
            sueldos[i] = teclado.nextInt();
        }
    }

    public void imprimir() {
        System.out.println("\nValores del vector:");
        for (int i = 0; i < sueldos.length; i++) {
            System.out.println("Posición " + i + ": " + sueldos[i]);
        }
    }

    public static void main(String[] args) {
        PruebaVector1 pv = new PruebaVector1();
        pv.cargar();
        pv.imprimir();
    }
}