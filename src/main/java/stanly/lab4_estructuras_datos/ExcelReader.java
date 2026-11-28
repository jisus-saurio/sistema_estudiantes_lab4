/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stanly.lab4_estructuras_datos;

// Manejo de archivos y lectura de datos
import java.io.File; // Acceder al archivo Excel.
import java.io.FileInputStream; // Leer el archivo.
import java.io.IOException; // Manejar errores de lectura.
import java.io.InputStream; // Crear un flujo de entrada.

// Normalización y colecciones
import java.text.Normalizer; // Quitar acentos del texto.
import java.util.ArrayList; // Almacenar los alumnos.
import java.util.HashMap; // Guardar columnas por nombre.
import java.util.Map; // Manejar datos clave-valor.

// Herramientas Apache POI para leer Excel
import org.apache.poi.ss.usermodel.Cell; // Acceder a las celdas.
import org.apache.poi.ss.usermodel.CellType; // Identificar tipos de datos.
import org.apache.poi.ss.usermodel.DataFormatter; // Formatear valores de celdas.
import org.apache.poi.ss.usermodel.FormulaEvaluator; // Evaluar fórmulas.
import org.apache.poi.ss.usermodel.Row; // Acceder a las filas.
import org.apache.poi.ss.usermodel.Sheet; // Acceder a las hojas.
import org.apache.poi.ss.usermodel.Workbook; // Representar el libro Excel.
import org.apache.poi.ss.usermodel.WorkbookFactory; // Abrir archivos Excel.

/**
 *
 * @author F
 */
public class ExcelReader {

    // Indices de las propiedades dentro del arreglo de columnas.
    private static final int CARNET = 0;
    private static final int NOMBRE = 1;
    private static final int APELLIDO = 2;
    private static final int EDAD = 3;
    private static final int CARRERA = 4;
    private static final int PROMEDIO = 5;
    private static final int ANIO_INGRESO = 6;
    private static final int TOTAL_COLUMNAS = 7;

    private final DataFormatter formateador = new DataFormatter();
    private FormulaEvaluator evaluador;

    /**
     * RF01 + RF02 + RF03: lee el Excel y devuelve los alumnos importados.
     *
     * @param rutaExcel ruta del archivo .xlsx (relativa a la carpeta del proyecto o absoluta)
     * @return ArrayList con un Alumno por cada fila valida; vacio si hubo un error
     */
    public ArrayList<Alumno> leerExcel(String rutaExcel) {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        File archivo = new File(rutaExcel);
        if (!archivo.exists() || !archivo.isFile()) {
            System.out.println("[Error] No se encontro el archivo Excel: " + archivo.getAbsolutePath());
            System.out.println("        Coloque el archivo en esa ruta o ajuste la variable rutaExcel en el menu.");
            return alumnos;
        }

        try (InputStream in = new FileInputStream(archivo);
             Workbook libro = WorkbookFactory.create(in)) {

            evaluador = libro.getCreationHelper().createFormulaEvaluator();
            Sheet hoja = libro.getSheetAt(0);

            Row encabezado = hoja.getRow(hoja.getFirstRowNum());
            if (encabezado == null) {
                System.out.println("[Error] La hoja del Excel esta vacia.");
                return alumnos;
            }

            int[] columnas = ubicarColumnas(encabezado);

            int leidas = 0;
            int omitidas = 0;

            // La primera fila son encabezados: se empieza en la siguiente.
            for (int i = hoja.getFirstRowNum() + 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (esFilaVacia(fila, columnas)) {
                    continue;
                }
                leidas++;
                try {
                    alumnos.add(convertirFila(fila, columnas));
                } catch (IllegalArgumentException e) {
                    omitidas++;
                    System.out.println("[Aviso] Fila " + (i + 1) + " omitida: " + e.getMessage());
                }
            }

            System.out.println("\n[OK] Importacion finalizada desde: " + archivo.getName());
            System.out.println("     Filas leidas: " + leidas
                    + " | Alumnos creados: " + alumnos.size()
                    + " | Filas omitidas: " + omitidas);

        } catch (IOException e) {
            System.out.println("[Error] No se pudo leer el archivo Excel: " + e.getMessage());
        } catch (Exception e) {
            // Archivo corrupto, formato no soportado (.xls viejo con extension cambiada, etc.)
            System.out.println("[Error] El archivo no es un Excel (.xlsx) valido: " + e.getMessage());
        }

        return alumnos;
    }

    /** RF02: convierte una fila en un Alumno, validando cada valor. */
    private Alumno convertirFila(Row fila, int[] col) {
        String carnet = textoObligatorio(fila, col[CARNET], "carnet");
        String nombre = textoObligatorio(fila, col[NOMBRE], "nombre");
        String apellido = textoObligatorio(fila, col[APELLIDO], "apellido");
        int edad = enteroObligatorio(fila, col[EDAD], "edad");
        String carrera = textoObligatorio(fila, col[CARRERA], "carrera");
        double promedio = decimalObligatorio(fila, col[PROMEDIO], "promedio");
        int anioIngreso = enteroObligatorio(fila, col[ANIO_INGRESO], "anioIngreso");

        if (edad < 0) {
            throw new IllegalArgumentException("la edad no puede ser negativa (" + edad + ")");
        }
        if (promedio < 0) {
            throw new IllegalArgumentException("el promedio no puede ser negativo (" + promedio + ")");
        }

        // Orden del constructor segun la clase Alumno del enunciado:
        // carnet, nombre, apellido, edad, carrera, promedio, anioIngreso
        return new Alumno(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso);
    }

    // ---------------------------------------------------------------------
    // Ubicacion de columnas
    // ---------------------------------------------------------------------

    /** Devuelve, para cada propiedad, el indice de columna donde esta en el Excel. */
    private int[] ubicarColumnas(Row encabezado) {
        Map<String, Integer> porNombre = new HashMap<>();
        for (Cell celda : encabezado) {
            String clave = normalizar(formateador.formatCellValue(celda));
            if (!clave.isEmpty()) {
                porNombre.put(clave, celda.getColumnIndex());
            }
        }

        int[] columnas = new int[TOTAL_COLUMNAS];
        columnas[CARNET] = buscar(porNombre, "carnet");
        columnas[NOMBRE] = buscar(porNombre, "nombre", "nombres");
        columnas[APELLIDO] = buscar(porNombre, "apellido", "apellidos");
        columnas[EDAD] = buscar(porNombre, "edad");
        columnas[CARRERA] = buscar(porNombre, "carrera");
        columnas[PROMEDIO] = buscar(porNombre, "promedio");
        columnas[ANIO_INGRESO] = buscar(porNombre, "anioingreso", "anoingreso", "aniodeingreso", "anodeingreso");

        for (int c : columnas) {
            if (c < 0) {
                // Algun encabezado no coincide: se usa el orden por defecto.
                System.out.println("[Aviso] Encabezados no reconocidos; se usara el orden de columnas por defecto "
                        + "(carnet, nombre, apellido, edad, carrera, promedio, anioIngreso).");
                return new int[]{0, 1, 2, 3, 4, 5, 6};
            }
        }
        return columnas;
    }

    private int buscar(Map<String, Integer> porNombre, String... alias) {
        for (String a : alias) {
            Integer indice = porNombre.get(a);
            if (indice != null) {
                return indice;
            }
        }
        return -1;
    }

    /** Minusculas, sin acentos, espacios ni simbolos: "Año Ingreso" -> "anoingreso". */
    private String normalizar(String texto) {
        String sinAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return sinAcentos.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    // ---------------------------------------------------------------------
    // Lectura de celdas
    // ---------------------------------------------------------------------

    private boolean esFilaVacia(Row fila, int[] columnas) {
        if (fila == null) {
            return true;
        }
        for (int c : columnas) {
            if (!leerTexto(fila, c).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private String leerTexto(Row fila, int columna) {
        Cell celda = fila.getCell(columna, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (celda == null) {
            return "";
        }
        return formateador.formatCellValue(celda, evaluador).trim();
    }

    private String textoObligatorio(Row fila, int columna, String campo) {
        String valor = leerTexto(fila, columna);
        if (valor.isEmpty()) {
            throw new IllegalArgumentException("falta el valor de '" + campo + "'");
        }
        return valor;
    }

    private int enteroObligatorio(Row fila, int columna, String campo) {
        double valor = decimalObligatorio(fila, columna, campo);
        if (valor != Math.rint(valor)) {
            throw new IllegalArgumentException("'" + campo + "' debe ser un numero entero (" + valor + ")");
        }
        return (int) valor;
    }

    private double decimalObligatorio(Row fila, int columna, String campo) {
        Cell celda = fila.getCell(columna, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (celda == null) {
            throw new IllegalArgumentException("falta el valor de '" + campo + "'");
        }

        // Si la celda es numerica (o una formula numerica) se toma el valor real,
        // no el formateado, para no perder decimales.
        CellType tipo = celda.getCellType();
        if (tipo == CellType.FORMULA) {
            tipo = evaluador.evaluateFormulaCell(celda);
        }
        if (tipo == CellType.NUMERIC) {
            return celda.getNumericCellValue();
        }

        String texto = leerTexto(fila, columna);
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("falta el valor de '" + campo + "'");
        }
        try {
            // Acepta "8,75" y "8.75"
            return Double.parseDouble(texto.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + campo + "' no es un numero valido (\"" + texto + "\")");
        }
    }
}
