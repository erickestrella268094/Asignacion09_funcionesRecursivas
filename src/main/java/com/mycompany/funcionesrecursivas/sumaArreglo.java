package com.mycompany.funcionesrecursivas;

public class sumaArreglo {
    //Version iterativa
    public static int sumaIterativa(int[] arreglo) {
        int suma = 0;
        for (int i = 0; i < arreglo.length; i++) {
            suma += arreglo[i];
        }
        return suma;
    }

    //Version recursiva
    public static int sumaRecursiva(int[] arreglo, int indice) {
        if (indice >= arreglo.length) {
            return 0;
        }
        return arreglo[indice] + sumaRecursiva(arreglo, indice + 1);
    }
}
