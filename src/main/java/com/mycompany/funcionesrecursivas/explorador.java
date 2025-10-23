package com.mycompany.funcionesrecursivas;

import java.io.File;

public class explorador {
    
    //metodo recursivo para imprimir archivos y carpetas
    public static void imprimirContenido(File directorio, String indentacion) {
        if (!directorio.exists()) {
            System.out.println(indentacion + "[No existe]: " + directorio.getAbsolutePath());
            return;
        }

        //caso base: si no es un directorio, imprimir el archivo
        if (directorio.isFile()) {
            System.out.println(indentacion + "Archivo: " + directorio.getName());
            return;
        }

        //caso recursivo: es un directorio
        System.out.println(indentacion + "Carpeta: " + directorio.getName());

        File[] archivos = directorio.listFiles();
        if (archivos != null) {
            for (File archivo : archivos) {
                imprimirContenido(archivo, indentacion + "    ");
            }
        }
    }
    
}




