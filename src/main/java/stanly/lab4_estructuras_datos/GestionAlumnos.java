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
public class GestionAlumnos {

    // Lista dinámica que almacena los objetos Alumno cargados en memoria
    private ArrayList<Alumno> alumnos;

    // Inicializa la lista vacía al crear una instancia de GestionAlumnos
    public GestionAlumnos() {
        this.alumnos = new ArrayList<>();
    }

    // Reemplaza la lista actual por una nueva (o una vacía si se pasa null)
    public void setAlumnos(ArrayList<Alumno> alumnos) {
        if (alumnos != null) {
            this.alumnos = alumnos;
        } else {
            this.alumnos = new ArrayList<>();
        }
    }

    // Devuelve la lista actual de alumnos
    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    // Indica si no hay alumnos registrados o si la lista es nula
    public boolean estaVacia() {
        return alumnos == null || alumnos.isEmpty();
    }

    // RF04: imprime todos los alumnos numerados o avisa si aún no se cargaron datos
    public void mostrarAlumnos() {
        if (estaVacia()) {
            System.out.println("\n[Aviso] No hay estudiantes cargados. Usa primero la opcion 1 para importar desde Excel.");
            return;
        }

        System.out.println("\n=== LISTADO DE ESTUDIANTES (" + alumnos.size() + ") ===");
        for (int i = 0; i < alumnos.size(); i++) {
            System.out.println((i + 1) + ". " + alumnos.get(i));
        }
    }

    // RF08: ordena la lista de alumnos usando Selection Sort según el comparador recibido
    public void ordenar(Comparator<Alumno> comparador) {
        Ordenamiento.selectionSort(alumnos, comparador);
    }
}