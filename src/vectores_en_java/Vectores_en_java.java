/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vectores_en_java;

import java.util.Random;


public class Vectores_en_java {

    public static int[] llenararreglo() {
        Random aleatorio = new Random();
        int[] a = new int[100];
        for (int i = 0; i < a.length; i++) {
            a[i] = aleatorio.nextInt(101);
        }
        return a;
    }

    public static int hallarmayor(int[] a) {
        int mayor = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > mayor) {
                mayor = a[i];
            }
        }
        return mayor;
    }

    public static int hallarmenor(int[] a) {
        int menor = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < menor) {
                menor = a[i];
            }
        }
        return menor;
    }

    public static boolean esprimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static double calcularpromedio(int[] a) {
        double suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma = suma + a[i];
        }
        return suma / a.length;
    }

    public static int sumarprimeroultimo(int[] a) {
        return a[0] + a[99];
    }

    public static boolean existecien(int[] a) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == 100) {
                return true;
            }
        }
        return false;
    }

    public static int[] ordenarascendente(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int auxiliar = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = auxiliar;
                }
            }
        }
        return a;
    }

    public static void main(String[] args) {
        int[] arreglo = llenararreglo();

        System.out.println("arreglo original:");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("posicion " + i + " valor: " + arreglo[i]);
        }

        System.out.println("el mayor es: " + hallarmayor(arreglo));
        System.out.println("el menor es: " + hallarmenor(arreglo));

        System.out.println("los primos son:");
        for (int i = 0; i < arreglo.length; i++) {
            if (esprimo(arreglo[i])) {
                System.out.println(arreglo[i]);
            }
        }

        System.out.println("los pares son:");
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] % 2 == 0) {
                System.out.println(arreglo[i]);
            }
        }

        System.out.println("el promedio es: " + calcularpromedio(arreglo));
        System.out.println("suma del primero y el ultimo: " + sumarprimeroultimo(arreglo));

        if (existecien(arreglo)) {
            System.out.println("existe cien");
        }

        // se ordena al final porque cambia el orden del arreglo
        arreglo = ordenarascendente(arreglo);
        System.out.println("arreglo ascendente:");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println(arreglo[i]);
        }
    }
}