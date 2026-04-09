import java.util.Scanner;

public class Operarios {

    private Scanner teclado;
    private int[] sueldos;

    public Operarios() {
        teclado = new Scanner(System.in);
        sueldos = new int[5];

        for (int f = 0; f < sueldos.length; f++) {
            System.out.print("Ingrese valor: ");
            sueldos[f] = teclado.nextInt();
        }
    }

    public void imprimir() {
        System.out.println("Sueldos ingresados:");
        for (int f = 0; f < sueldos.length; f++) {
            System.out.println(sueldos[f]);
        }
    }

    public static void main(String[] ar) {
        Operarios op = new Operarios();
        op.imprimir();
    }
}