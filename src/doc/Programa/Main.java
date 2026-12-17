package doc.Programa;

import java.util.Scanner;



public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la frase que quieres analizar");
        String frase = sc.nextLine().toLowerCase();
        int nCaracteres = Helper.numeroCaracteres(frase);
        System.out.printf("%nEl numero de caracteres de la frase es: %d", nCaracteres);
        int nVocales = Helper.numeroVocales(frase);
        System.out.printf("%nEl numero de vocales en la frase es: %d", nVocales);
    }


}
