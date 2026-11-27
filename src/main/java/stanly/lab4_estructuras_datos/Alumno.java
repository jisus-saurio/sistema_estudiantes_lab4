/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanly.lab4_estructuras_datos;

/**
 *
 * @author F
 */
public class Alumno {
    // Datos principales del estudiante (privados para proteger su acceso)
    private String carnet;
    private String nombre;
    private String apellido;
    private int edad;
    private String carrera;
    private double promedio;
    private int anioIngreso;

    // Crea un Alumno vacío sin asignar valores iniciales
    public Alumno() {
    }

    // Crea un Alumno asignando todos sus datos desde el inicio
    public Alumno(String carnet, String nombre, String apellido, int edad,
                  String carrera, double promedio, int anioIngreso) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
        this.anioIngreso = anioIngreso;
    }

    // Métodos para obtener y cambiar cada dato del alumno
    public String getCarnet() { return carnet; }
    public void setCarnet(String carnet) { this.carnet = carnet; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }
    public void setPromedio(double promedio) { this.promedio = promedio; }

    public int getAnioIngreso() { return anioIngreso; }
    public void setAnioIngreso(int anioIngreso) { this.anioIngreso = anioIngreso; }

    // Formatea los datos del alumno en una sola fila legible para consola
    @Override
    public String toString() {
        return String.format("Carnet: %-10s | Nombre: %-12s | Apellido: %-12s | Edad: %2d | Carrera: %-22s | Promedio: %5.2f | Ingreso: %d",
                carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }
}