/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanly.lab4_estructuras_datos;
import java.util.ArrayList;

/**
 *
 * @author stanl
 */
public class GestionAlumnos {

    private ArrayList<Alumno> alumnos;

    public GestionAlumnos() {
        this.alumnos = new ArrayList<>();
    }

    public void setAlumnos(ArrayList<Alumno> alumnos) {
        if (alumnos != null) {
            this.alumnos = alumnos;
        } else {
            this.alumnos = new ArrayList<>();
        }
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    public boolean estaVacia() {
        return alumnos == null || alumnos.isEmpty();
    }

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
}