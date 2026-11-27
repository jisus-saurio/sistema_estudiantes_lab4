/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package stanly.lab4_estructuras_datos;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author stanl
 */
public class Lab4_estructuras_datos {

    // Nombre/ruta del archivo Excel ubicado en la raíz del proyecto
    private static final String RUTA_EXCEL = "estudiantes.xlsx";

    public static void main(String[] args) {
        // Inicializa lector de consola, gestor de alumnos y lector de Excel
        Scanner scanner = new Scanner(System.in);
        GestionAlumnos gestion = new GestionAlumnos();
        ExcelReader lector = new ExcelReader();

        int opcion;
        // Repite el menú hasta que el usuario elija salir (opción 6)
        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    // Importa los estudiantes desde el Excel y los guarda en la lista
                    System.out.println("\nImportando registros desde: " + RUTA_EXCEL);
                    ArrayList<Alumno> importados = lector.leerExcel(RUTA_EXCEL);
                    gestion.setAlumnos(importados);
                    break;

                case 2:
                    // Muestra todos los alumnos cargados actualmente
                    gestion.mostrarAlumnos();
                    break;

                case 3:
                    // Ordena por carnet de forma ascendente y muestra el resultado
                    ordenarYMostrar(gestion, ComparadoresAlumno.porCarnetAsc(), "CARNET (ASCENDENTE)");
                    break;

                case 4:
                    // Ordena por apellido de forma ascendente y muestra el resultado
                    ordenarYMostrar(gestion, ComparadoresAlumno.porApellidoAsc(), "APELLIDO (ASCENDENTE)");
                    break;

                case 5:
                    // Ordena por promedio de mayor a menor y muestra el resultado
                    ordenarYMostrar(gestion, ComparadoresAlumno.porPromedioDesc(), "PROMEDIO (DESCENDENTE)");
                    break;

                case 6:
                    // Cierra el ciclo para terminar el programa
                    System.out.println("\nSaliendo del sistema. ¡Hasta pronto!");
                    break;

                default:
                    // Avisa si se eligió un número fuera del rango 1-6
                    System.out.println("\n[Error] Opcion no valida. Ingrese un numero entre 1 y 6.");
                    break;
            }

        } while (opcion != 6);

        // Libera el recurso del Scanner al finalizar
        scanner.close();
    }

    // Imprime en consola las opciones disponibles del menú
    private static void mostrarMenu() {
        System.out.println("\n==========================================");
        System.out.println("        MENU PRINCIPAL - LABORATORIO 4");
        System.out.println("==========================================");
        System.out.println("1. Importar estudiantes desde Excel");
        System.out.println("2. Mostrar estudiantes importados");
        System.out.println("3. Ordenar por carnet (ascendente)");
        System.out.println("4. Ordenar por apellido (ascendente)");
        System.out.println("5. Ordenar por promedio (descendente)");
        System.out.println("6. Salir");
        System.out.println("==========================================");
    }

    // Valida que haya datos, aplica el comparador indicado y muestra la lista ordenada
    private static void ordenarYMostrar(GestionAlumnos gestion, Comparator<Alumno> comparador, String criterio) {
        if (gestion.estaVacia()) {
            System.out.println("\n[Aviso] Primero debe importar los estudiantes (Opcion 1).");
            return;
        }

        gestion.ordenar(comparador);

        System.out.println("\n=== RESULTADOS ORDENADOS POR " + criterio + " ===");
        gestion.mostrarAlumnos();
    }

    // Lee una entrada de consola y repite hasta recibir un número entero válido
    private static int leerEntero(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Debe ingresar un numero entero valido.");
            }
        }
    }
}