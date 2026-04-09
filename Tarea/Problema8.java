import java.util.Scanner;

public class Problema8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cad = sc.nextLine();

        System.out.println(cad.substring(0, cad.length()/2));
        System.out.println(cad.charAt(cad.length()-1));

        String inv = "";
        for(int i = cad.length()-1; i >= 0; i--)
            inv += cad.charAt(i);

        System.out.println(inv);

        for(int i=0;i<cad.length();i++)
            System.out.print(cad.charAt(i)+"-");

        int vocales = 0;
        for(char c: cad.toLowerCase().toCharArray())
            if("aeiou".indexOf(c)!=-1) vocales++;

        System.out.println("\nVocales: "+vocales);

        if(cad.equalsIgnoreCase(inv))
            System.out.println("Es palindromo");
    }
}