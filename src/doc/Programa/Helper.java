package doc.Programa;

/**
 * clase  Helper con metodos staticos para analizar datos de una frase.
 * @author manuel
 * @version 1.0.0
 */
public class Helper {
    /**
     * <p>Metodo que obtiene el nº de caracteres de una frase</p>
     * <p>Entendido por caracter letras,numeros</p>
     * <p>Espacios en blancos y resto de caracteres</p>
     * @param frase frase de la que se va a obtener el nº de caracteres.
     * @return el nº de caracteres que contiene la frase
     */
    public static int obtenerNumeroCaracteres (String frase){
        return frase.length();
    }

    /**
     * <p>Metodo que obtiene el nº de vocales de una frase.</p>
     * <p>Vocales con acentos incluidas.</p>
     *@param frase frase de la que se va a obtener el nº de vocales.
     * @return el nº de vocales de la frase.
     */
    public static int obtenerNumeroVocales (String frase){
        int contador = 0;
        for (int i = 0; i < frase.length(); i++) {
            String caracter = frase.charAt(i) + "";
            if (caracter.matches("[aeiouáéíóúü]"))
            contador++;
        }
        return contador;
        }

    /**
     * <p>Metodo que obtiene el numero de consonantes de una frase.</p>
     * @param frase frase de la que se obtener el nº de consonantes.
     * @return el nº de consonantes de la frase.
     */
    public static int obtenerNumeroConsonantes(String frase){
    String fraseLimpia = frase.replaceAll("[\\W\\d_]","");
    int nVocales =obtenerNumeroVocales(fraseLimpia);


        return fraseLimpia.length() - nVocales;
    }

    /**
     * <p>Metodo en el que se comprueba si una frase contiene una palabra concreta.</>
     * @param frase frase que se comprobara para saber si contiene la palabra.
     * @param palabra palabra que se comprobara si esta contenida en la frase.
     * @return devuelve un boolean con true si contiene la palabra y false si no la contiene.
     */
    public static boolean continenPalabra (String frase, String palabra){
    return frase.contains(palabra);

    }
    }

