package com.mycompany.funcionesrecursivas;

public class contarOcurrencias {
    
    //version iterativa
    public static int contarIterativo(int[] arreglo, int x) {
        int contador = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == x) {
                contador++;
            }
        }
        return contador;
    }

    //Version recursiva
    public static int contarRecursivo(int[] arreglo, int x, int indice) {
        //Caso base: indice fuera de rango
        if (indice >= arreglo.length) {
            return 0;
        }
        //Caso recursivo: si el actual es igual a x, suma 1 + recursion en el resto
        return (arreglo[indice] == x ? 1 : 0) + contarRecursivo(arreglo, x, indice + 1);
    }
    
}




