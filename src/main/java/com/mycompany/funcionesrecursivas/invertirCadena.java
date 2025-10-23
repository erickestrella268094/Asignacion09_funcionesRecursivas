package com.mycompany.funcionesrecursivas;

public class invertirCadena {
    
    //version iterativa
    public static String invertirIterativo(String cadena) {
        String invertida = "";
        for (int i = cadena.length() - 1; i >= 0; i--) {
            invertida += cadena.charAt(i);
        }
        return invertida;
    }

    //Version recursiva
    public static String invertirRecursivo(String cadena) {
        //Caso base: cadena vacia o de un solo caracter
        if (cadena.length() <= 1) {
            return cadena;
        }
        // caso recursivo: ultimo caracter + invertir el resto
        return cadena.charAt(cadena.length() - 1) + invertirRecursivo(cadena.substring(0, cadena.length() - 1));
    }
    
}
