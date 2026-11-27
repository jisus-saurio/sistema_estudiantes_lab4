/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanly.lab4_estructuras_datos;
import java.util.Comparator;
/**
 *
 * @author stanl
 */
public class ComparadoresAlumno {

    // Ordena alumnos por carnet de forma ascendente (A-Z), ignorando mayúsculas/minúsculas
    public static Comparator<Alumno> porCarnetAsc() {
        return new Comparator<Alumno>() {
            @Override
            public int compare(Alumno a, Alumno b) {
                return a.getCarnet().compareToIgnoreCase(b.getCarnet());
            }
        };
    }

    // Ordena alumnos por apellido de forma ascendente (A-Z), ignorando mayúsculas/minúsculas
    public static Comparator<Alumno> porApellidoAsc() {
        return new Comparator<Alumno>() {
            @Override
            public int compare(Alumno a, Alumno b) {
                return a.getApellido().compareToIgnoreCase(b.getApellido());
            }
        };
    }

    // Ordena alumnos por promedio de mayor a menor (b contra a)
    public static Comparator<Alumno> porPromedioDesc() {
        return new Comparator<Alumno>() {
            @Override
            public int compare(Alumno a, Alumno b) {
                return Double.compare(b.getPromedio(), a.getPromedio());
            }
        };
    }
}