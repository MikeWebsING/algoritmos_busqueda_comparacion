/*
 * Proyecto: Comparación de Algoritmos de Búsqueda (Secuencial vs. Binaria)
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que compara la eficiencia de los algoritmos de búsqueda secuencial y binaria en arreglos.
 */

package pkg23630159_23;

import java.util.Random;

public class Main {

    public static int[] Arr = new int[100];
    public static int ArrOrd[] = new int[100];
    public static int n = 100;

    public static void GeneraArreglo() {
        Random random = new Random();
        for (int i = 0; i < n; i++) {
            Arr[i] = random.nextInt(n) + 1;
        }
    }

    public static void ImprimeArreglo(int[] A) {
        for (int i = 0; i < n; i++) {
            System.out.print(A[i] + " ");
        }
        System.out.println("");
    }

    public static int[] BurbujaSimple(int A[]) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i] < A[j]) {
                    int Aux = A[i];
                    A[i] = A[j];
                    A[j] = Aux;
                }
            }
        }
        return A;
    }

    public static boolean BuscaSecuencial(int[] A, int EB) {
        for (int i = 0; i < n; i++) {
            if (EB == A[i]) {
                return true;
            }
        }
        return false;
    }

    public static boolean BuscaBinaria(int[] A, int EB) {
        int Li = 0, Ls = A.length - 1;
        int piv;
        while (Li <= Ls) {
            piv = (Li + Ls) / 2;
            if (EB == A[piv]) {
                return true;
            } else if (EB < A[piv]) {
                Ls = piv - 1;
            } else {
                Li = piv + 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        long Ti1, Tf1, Tt1, Ti2, Tf2, Tt2;
        Ti1 = System.currentTimeMillis();
        System.out.println("Busqueda Secuencial");
        GeneraArreglo();
        ImprimeArreglo(Arr);
        if (BuscaSecuencial(Arr, 100)) {
            System.out.println("Si esta");
        } else {
            System.out.println("No esta");
        }
        Tf1 = System.currentTimeMillis();
        Tt1 = Tf1 - Ti1;
        System.out.println("El timpo de ejecucion fue de " + Tt1 + " Milisegundos\n");
        Ti2 = System.currentTimeMillis();
        System.out.println("Busqueda Binaria");
        ArrOrd = BurbujaSimple(Arr);
        ImprimeArreglo(ArrOrd);
        if (BuscaBinaria(Arr, 100)) {
            System.out.println("Si esta");
        } else {
            System.out.println("No esta");
        }
        Tf2 = System.currentTimeMillis();
        Tt2 = Tf2 - Ti2;
        System.out.println("El timpo de ejecucion fue de " + Tt2 + " Milisegundos\n");
        if (Tt1 < Tt2) {
            System.out.println("La Busqueda secuencial fue mas eficioente");
        } else {
            System.out.println("La Busqueda Binaria fue mas eficiente");
        }

    }
}
