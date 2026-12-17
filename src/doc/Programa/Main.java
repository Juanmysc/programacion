package doc.Programa;

import java.sql.SQLOutput;
import java.util.Scanner;



public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime la frase que quieres analizar");
        String frase = sc.nextLine().toLowerCase();
        int nCaracteres = Helper.obtenerNumeroCaracteres(frase);
        System.out.printf("%nEl numero de caracteres de la frase es: %d", nCaracteres);
        int nVocales = Helper.obtenerNumeroVocales(frase);
        System.out.printf("%nEl numero de vocales en la frase es: %d", nVocales);
        int nConsonantes = Helper.obtenerNumeroConsonantes(frase);
        System.out.printf("%nEl numero de consonantes en la frase es: %d", nConsonantes);
        System.out.println("Dime una palabra que quieras comprobar si esta en la frase: ");
        String palabra = sc.nextLine().toLowerCase();
        sc.close();
        String mensaje = Helper.continenPalabra(frase, palabra)? "SI, contiene la palabra" : "No, no contiene la palabra" ;
        System.out.println(mensaje);
    }


}
