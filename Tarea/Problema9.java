import java.util.Scanner;

public class Problema9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nombres = new String[5];
        String[] correos = new String[5];

        for(int i=0;i<5;i++){
            nombres[i]=sc.next();
            correos[i]=sc.next();
        }

        for(int i=0;i<5;i++)
            System.out.println(nombres[i]+" "+correos[i]);

        System.out.print("Buscar: ");
        String buscar = sc.next();

        for(int i=0;i<5;i++)
            if(nombres[i].equals(buscar))
                System.out.println(correos[i]);

        for(String c: correos)
            if(!c.contains("@"))
                System.out.println("Correo inválido: "+c);
    }
}