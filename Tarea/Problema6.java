public class Problema6 {
    String nombre;
    double sueldo;

    public Problema6(String n, double s) {
        nombre = n;
        sueldo = s;
    }

    public void imprimir() {
        System.out.println(nombre + " - " + sueldo);
    }

    public void impuestos() {
        if (sueldo > 3000)
            System.out.println("Debe pagar impuestos");
    }

    public static void main(String[] args) {
        Problema6 e = new Problema6("Luis", 3500);
        e.imprimir();
        e.impuestos();
    }
}