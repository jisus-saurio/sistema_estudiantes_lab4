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
    
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestionAlumnos gestion = new GestionAlumnos();
        
        // !!!! SOLO PARA PRUEBA !!!!
        // ESTUDIANTES DE PRUEBA
        gestion.getAlumnos().add(new Alumno(
            "A003", "Carlos", "Zamora", 20, "Computacion", 8.5, 2024
        ));

        gestion.getAlumnos().add(new Alumno(
            "A001", "Ana", "Alvarez", 19, "Computacion", 9.5, 2025
        ));

        gestion.getAlumnos().add(new Alumno(
            "A002", "Pedro", "Martinez", 21, "Sistemas", 7.8, 2023
        ));
        
        // ESTUDIANTES DE PRUEBA
gestion.getAlumnos().add(new Alumno(
    "A003", "Carlos", "Zamora", 20, "Computacion", 8.5, 2024
));

gestion.getAlumnos().add(new Alumno(
    "A001", "Ana", "Alvarez", 19, "Computacion", 9.5, 2025
));

gestion.getAlumnos().add(new Alumno(
    "A002", "Pedro", "Martinez", 21, "Sistemas", 7.8, 2023
));
        // !!!! SOLO PARA PRUEBA !!!!

        // Ruta o nombre del archivo Excel (.xlsx)
        String rutaExcel = "estudiantes.xlsx";

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero(scanner, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    // RF01, RF02, RF03: Importar estudiantes desde Excel y guardar en ArrayList<Alumno>
                    // ExcelReader reader = new ExcelReader();
                    // ArrayList<Alumno> importados = reader.leerExcel(rutaExcel);
                    // gestion.setAlumnos(importados);
                    System.out.println("\n[Pendiente conectar] Importando registros desde: " + rutaExcel);
                    break;

                case 2:
                    // RF04: Mostrar todos los estudiantes importados
                    gestion.mostrarAlumnos();
                    break;

                case 3:
                    // RF05 + RF08: Ordenar por carnet (ascendente) con Selection Sort
                    Comparator<Alumno> comparadorCarnet =
                        Comparator.comparing(
                            Alumno::getCarnet,
                            String.CASE_INSENSITIVE_ORDER
                        );

                    ordenarYMostrar(
                        gestion,
                        comparadorCarnet,
                        "CARNET (ASCENDENTE)"
                    );
                    break;

                case 4:
                    // RF06 + RF08: Ordenar por apellido (ascendente) con Selection Sort
                    Comparator<Alumno> comparadorApellido =
                        Comparator.comparing(
                            Alumno::getApellido,
                            String.CASE_INSENSITIVE_ORDER
                        );

                        ordenarYMostrar(
                        gestion,
                        comparadorApellido,
                        "APELLIDO (ASCENDENTE)"
                    );
                    break;

                case 5:
                    // RF07 + RF08: Ordenar por promedio (descendente) con Selection Sort
                    Comparator<Alumno> comparadorPromedio =
                            Comparator.comparingDouble(Alumno::getPromedio)
                                    .reversed();
                    
                    ordenarYMostrar(
                        gestion,
                        comparadorPromedio, // Conectar Comparator de promedio descendente
                        "PROMEDIO (DESCENDENTE)"
                    );
                    break;

                case 6:
                    // RF09: Salir
                    System.out.println("\nSaliendo del sistema. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("\n[Error] Opcion no valida. Ingrese un numero entre 1 y 6.");
                    break;
            }

        } while (opcion != 6);

        scanner.close();
    }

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

    private static void ordenarYMostrar(GestionAlumnos gestion, Comparator<Alumno> comparador, String criterio) {
        if (gestion.estaVacia()) {
            System.out.println("\n[Aviso] Primero debe importar los estudiantes (Opcion 1).");
            return;
        }
        if (comparador == null) {
            System.out.println("\n[Aviso] Aun no se ha conectado el Comparator para: " + criterio);
            return;
        }

        ArrayList<Alumno> lista = gestion.getAlumnos();

        // RF08: Llamada al algoritmo manual Selection Sort
        // Ordenamiento.selectionSort(lista, comparador);
        gestion.selectionSort(comparador);

        System.out.println("\n=== RESULTADOS ORDENADOS POR " + criterio + " ===");

        gestion.mostrarAlumnos();
    }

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
