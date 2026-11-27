/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanly.lab4_estructuras_datos;
import java.util.ArrayList;
import java.util.Comparator;
/**
 *
 * @author stanl
 */
public class Ordenamiento {

    // Ordena la lista de alumnos in-place según el criterio definido por el Comparator
    public static void selectionSort(ArrayList<Alumno> lista, Comparator<Alumno> comparador) {
        // Si no hay lista, comparador o elementos suficientes para ordenar, termina sin hacer nada
        if (lista == null || comparador == null || lista.size() < 2) {
            return;
        }

        int n = lista.size();

        // Recorre cada posición donde se colocará el siguiente elemento ordenado
        for (int i = 0; i < n - 1; i++) {
            // Asume inicialmente que el elemento en la posición i es el primero según el criterio
            int indiceMenor = i;

            // Busca en el resto de la lista si existe algún elemento que vaya antes que indiceMenor
            for (int j = i + 1; j < n; j++) {
                if (comparador.compare(lista.get(j), lista.get(indiceMenor)) < 0) {
                    indiceMenor = j;
                }
            }

            // Si se encontró un elemento anterior en otra posición, intercambia ambos en la lista
            if (indiceMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temporal);
            }
        }
    }
}