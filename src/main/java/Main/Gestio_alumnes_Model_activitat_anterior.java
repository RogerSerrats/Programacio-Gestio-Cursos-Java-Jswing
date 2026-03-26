/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;

/**
 *
 * @author rugi2
 */
import java.io.*;
import java.util.*;
import Classes.Alumne;
public class Gestio_alumnes_Model_activitat_anterior {
    private static final String ARCHIVO = "registro.txt";
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("Menú");
            System.out.println("1. Agregar alumno");
            System.out.println("2. Mostrar lista");
            System.out.println("3. Eliminar alumno por DNI");
            System.out.println("4. Buscar alumno por DNI");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {
                case 1: 
                    Agregar();
                    break;
                case 2: 
                    Mostrar();
                    break;
                case 3: 
                        Eliminar();
                        break;
                case 4:  
                        Buscar();
                        break;
                case 5: 
                    System.out.println("Cerrando programa"); 
            }
        } while (opcion != 5);
    }

    private static void Agregar() {
        System.out.print("Introduzca el Nombre: "); 
        String nom = sc.nextLine();
        System.out.print("Introduzca el Apellido: "); 
        String ape = sc.nextLine();
        System.out.print("Introduzca la Edad: "); 
        int edad = sc.nextInt(); sc.nextLine();
        System.out.print("Introduzca el Curso: "); 
        String cur = sc.nextLine();
        System.out.print("Introduzca el DNI: "); 
        String dni = sc.nextLine();

        
        if (existeDni(dni)) {
            System.out.println("Este Alumno ya existte");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO, true))) {
            Alumne a = new Alumne(nom, ape, edad,dni);
            bw.write(a.toString());
            bw.newLine();
            System.out.println("Alumno registrado con éxito.");
        } catch (IOException e) {
            System.out.println("No se ha podido escribr el Archivo: " + e.getMessage());
        }
    }

    private static void Mostrar() {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            System.out.println("Lista de Alumnos");
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                System.out.printf("DNI: %s | %s %s | Edad: %s | Curso: %s%n", 
                                  datos[4], datos[0], datos[1], datos[2], datos[3]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("El registro está vacío.");
        } catch (IOException e) {
            System.out.println("No se ha podido leer el archivo.");
        }
    }

    private static void Buscar() {
        System.out.print("Itroduzca el DNI que quiere buscar: ");
        String dniBusqueda = sc.nextLine();
        boolean encontrado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.contains(dniBusqueda)) {
                    System.out.println("Alumno encontrado: " + linea);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) System.out.println("Este alumno no existe");
        } catch (IOException e) {
            System.out.println("Error en la búsqueda.");
        }
    }

    private static void Eliminar() {
        Mostrar();
        System.out.print("Introduzca el DNI del alumno que quiere eliminar: ");
        String dniEliminar = sc.nextLine();
        File archivoOriginal = new File(ARCHIVO);
        File archivoTemporal = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(archivoOriginal));
             BufferedWriter bw = new BufferedWriter(new FileWriter(archivoTemporal))) {
            
            String linea;
            boolean borrado = false;
            while ((linea = br.readLine()) != null) {
                if (!linea.endsWith(dniEliminar)) {
                    bw.write(linea);
                    bw.newLine();
                } else {
                    borrado = true;
                }
            }
            
            if (borrado) {
                System.out.println("Alumno eliminado con exito.");
            }
        } catch (IOException e) {
            System.out.println("No se ha podido eliminar al Alumno.");
        }
        
        archivoOriginal.delete();
        archivoTemporal.renameTo(archivoOriginal);
    }

    private static boolean existeDni(String dni) {
        try (BufferedReader br = new BufferedReader(new FileReader(ARCHIVO))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.endsWith(dni)) return true;
            }
        } catch (IOException e) { return false; }
        return false;
    }
}