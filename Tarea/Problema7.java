public class Problema7 {
    int a, b;

    public Problema7(int x, int y) {
        a = x;
        b = y;
    }

    public void suma() { System.out.println(a + b); }
    public void resta() { System.out.println(a - b); }
    public void mult() { System.out.println(a * b); }
    public void div() { System.out.println(a / b); }

    public static void main(String[] args) {
        Problema7 op = new Problema7(10, 5);
        op.suma();
        op.resta();
        op.mult();
        op.div();
    }
}