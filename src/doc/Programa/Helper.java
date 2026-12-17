package doc.Programa;
public class Helper {
    public static int obtenerNumeroCaracteres (String frase){
        return frase.length();
    }
    public static int obtenerNumeroVocales (String frase){
        int contador = 0;
        for (int i = 0; i < frase.length(); i++) {
            String caracter = frase.charAt(i) + "";
            if (caracter.matches("[aeiouáéíóúü]"))
            contador++;
        }
        return contador;
        }
    public static int obtenerNumeroConsonantes(String frase){
    String fraseLimpia = frase.replaceAll("[\\W\\d_]","");
    int nVocales =obtenerNumeroVocales(fraseLimpia);


        return fraseLimpia.length() - nVocales;
    }
    public static boolean continenPalabra (String frase, String palabra){
    return frase.contains(palabra);

    }
    }

