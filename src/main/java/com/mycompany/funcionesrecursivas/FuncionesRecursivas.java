package com.mycompany.funcionesrecursivas;

import java.io.File;
import java.util.Scanner;

public class FuncionesRecursivas {

    public static void main(String[] args) {
        
        Scanner Entrada = new Scanner(System.in);
        int opcion;
        do{
            System.out.println("MENU DE OPCIONES");
            System.out.println("1.- Suma de elementos de un arreglo...");
            System.out.println("2.- Contar ocurrencias...");
            System.out.println("3.- Imprimir archivos y carpetas...");
            System.out.println("4.- Invertir una cadena...");
            System.out.println("5.- Numero palindromo");
            System.out.println("6.- Salir...");
            System.out.print("Selecciona una opcion: ");
            
            opcion = Entrada.nextInt();
            Entrada.nextLine();
            
            switch (opcion){
                case 1:
                    System.out.print("Ingresa el tamaño del arreglo: ");
                    int tamaño = Entrada.nextInt();
                    int[] arreglo = new int[tamaño];

                    for (int i = 0; i < tamaño; i++) {
                        System.out.print("Elemento " + (i + 1) + ": ");
                        arreglo[i] = Entrada.nextInt();
                    }

                    //Llamadas a los metodos de sumaArreglo
                    int sumaIterativa = sumaArreglo.sumaIterativa(arreglo);
                    int sumaRecursiva = sumaArreglo.sumaRecursiva(arreglo, 0);

                    System.out.println("Suma iterativa: " + sumaIterativa);
                    System.out.println("Suma recursiva: " + sumaRecursiva);
                    break;
                    
                case 2:
                    System.out.print("Ingresa el tamaño del arreglo: ");
                    int tamaño2 = Entrada.nextInt();
                    int[] arreglo2 = new int[tamaño2];

                    for (int i = 0; i < tamaño2; i++) {
                        System.out.print("Elemento " + (i + 1) + ": ");
                        arreglo2[i] = Entrada.nextInt();
                    }

                    System.out.print("Ingresa el valor a buscar: ");
                    int x = Entrada.nextInt();

                    int ocurrenciasIterativas = contarOcurrencias.contarIterativo(arreglo2, x);
                    int ocurrenciasRecursivas = contarOcurrencias.contarRecursivo(arreglo2, x, 0);

                    System.out.println("Ocurrencias (iterativo): " + ocurrenciasIterativas);
                    System.out.println("Ocurrencias (recursivo): " + ocurrenciasRecursivas);
                    break;
                    
                case 3:
                    System.out.print("Ingresa la ruta del directorio raiz: ");
                    String ruta = Entrada.nextLine();
                    File raiz = new File(ruta);

                    System.out.println("Contenido del directorio:");
                    explorador.imprimirContenido(raiz, "");
                    break;
                    
                case 4:
                    System.out.print("Ingresa una cadena: ");
                    String texto = Entrada.nextLine();

                    String invertidaIterativa = invertirCadena.invertirIterativo(texto);
                    String invertidaRecursiva = invertirCadena.invertirRecursivo(texto);

                    System.out.println("Cadena invertida (iterativa): " + invertidaIterativa);
                    System.out.println("Cadena invertida (recursiva): " + invertidaRecursiva);
                    break;
                    
                case 5:
                    System.out.print("Ingresa un numero entero: ");
                    int numero = Entrada.nextInt();

                    boolean resultadoIterativo = numeroPalindromo.esPalindromoIterativo(numero);
                    boolean resultadoRecursivo = numeroPalindromo.esPalindromoRecursivo(numero);

                    System.out.println("Es palindromo? (iterativo): " + resultadoIterativo);
                    System.out.println("Es palindromo? (recursivo): " + resultadoRecursivo);
                    break;
            }
        }while(opcion!=6);
    }
    
}


