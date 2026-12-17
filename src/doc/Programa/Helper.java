package doc.Programa;

import java.util.ArrayList;
import java.util.List;

public class Helper {
    public static int numeroCaracteres (String frase){
        return frase.length();
    }
    public static int numeroVocales (String frase){
        int contador = 0;
        for (int i = 0; i < frase.length(); i++) {
            String caracter = frase.charAt(i) + "";
            if (caracter.matches(regex:"[aeiouáéíóúü]"))
            contador++;
        }
        return contador;
        }
    public int obtenerNumeroConsonantesCadena(String frase){


        return 0;
    }

    }

