package com.mycompany.funcionesrecursivas;

public class numeroPalindromo {
    
    // Version iterativa
    public static boolean esPalindromoIterativo(int numero) {
        String original = String.valueOf(numero);
        int izquierda = 0;
        int derecha = original.length() - 1;

        while (izquierda < derecha) {
            if (original.charAt(izquierda) != original.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }

    //version recursiva
    public static boolean esPalindromoRecursivo(String cadena) {
        //caso base: cadena vacia o de un solo caracter
        if (cadena.length() <= 1) {
            return true;
        }

        //caso base: extremos diferentes - no es palindromo
        if (cadena.charAt(0) != cadena.charAt(cadena.length() - 1)) {
            return false;
        }

        //caso recursivo: comparar extremos y recortar
        return esPalindromoRecursivo(cadena.substring(1, cadena.length() - 1));
    }

    //metodo auxiliar para convertir numero a cadena y llamar a la recursiva
    public static boolean esPalindromoRecursivo(int numero) {
        return esPalindromoRecursivo(String.valueOf(numero));
    }
    
}


