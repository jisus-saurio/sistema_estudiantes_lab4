# 🎓 Laboratorio 4 – Gestión de Alumnos

**Programación Orientada a Objetos y Estructuras de Datos**
Universidad Francisco Gavidia · Docente: Rene Antonio Iraheta Reyes

---

## 📖 ¿Qué hace el proyecto?

Aplicación de consola en **Java + Maven** que:

1. Lee un archivo **Excel (.xlsx)** con **Apache POI**.
2. Convierte cada fila en un objeto `Alumno`.
3. Los guarda en un `ArrayList<Alumno>`.
4. Los muestra en pantalla.
5. Los ordena con **Selection Sort** (hecho a mano) usando **Comparator**:
   - Por **carnet** (ascendente)
   - Por **apellido** (ascendente)
   - Por **promedio** (descendente)

---

## 🗂️ Estructura

```
src/main/java/stanly/lab4_estructuras_datos/
├── Lab4_estructuras_datos.java   → Menú principal (main)
├── Alumno.java                   → Datos del estudiante
├── ExcelReader.java              → Lee el Excel con Apache POI
├── GestionAlumnos.java           → Administra la lista de alumnos
├── ComparadoresAlumno.java       → Criterios de ordenamiento
└── Ordenamiento.java             → Algoritmo Selection Sort
estudiantes.xlsx                  → Archivo Excel (en la raíz del proyecto)
```

---

## ▶️ Cómo ejecutarlo

**Requisitos:** JDK, Maven y Apache NetBeans.

1. Abrir el proyecto en NetBeans (`File → Open Project`).
2. Verificar que `estudiantes.xlsx` esté en la **raíz del proyecto** (junto al `pom.xml`).
3. Clic derecho en el proyecto → **Clean and Build** (descarga Apache POI).
4. Ejecutar la clase `Lab4_estructuras_datos` (clic derecho → **Run File**).

---

## 📊 Formato del Excel

La primera fila son los encabezados (no se lee como registro):

| carnet | nombre | apellido | edad | carrera | promedio | anioIngreso |
|---|---|---|---|---|---|---|

Las filas con datos faltantes o inválidos se omiten y se muestra un aviso.

---

## 🎮 Menú

```
1. Importar estudiantes desde Excel
2. Mostrar estudiantes importados
3. Ordenar por carnet (ascendente)
4. Ordenar por apellido (ascendente)
5. Ordenar por promedio (descendente)
6. Salir
```

> Primero se debe usar la opción **1** para cargar los datos.

---
