/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controller;
import Classes.Alumne;
import Main.Main;
import java.io.IOException;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import javax.swing.DefaultListModel;

/**
 *
 * @author rugi2
 */
public class ControladorAlumnos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
     public static void añadir(Alumne alumne, String curso) throws IOException {
         
         if(alumne.getNombre()!= null && alumne.getApellido()!= null && alumne.getEdad()!= 0 && alumne.getDni()!= null){
         
            File archivoCurso = new File(Main.rutaArchivo + File.separator + curso + File.separator + "alumnos.txt");
            boolean existe = existeDni(alumne.getDni(),archivoCurso);
            if (existe== false){
     try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivoCurso, true))) {
            
            bw.write(alumne.toString());
            bw.newLine();
            
        } catch (IOException e) {
            
        }
            }
         }
    }
     public static DefaultListModel<String> actualizar(String course) {
     DefaultListModel<String> modelo = new DefaultListModel<>();
        File studentFile = new File(Main.rutaArchivo + File.separator + course + File.separator + "alumnos.txt");
 
        if (!studentFile.exists()) {
            System.err.println("El archivo no existe: " + studentFile.getAbsolutePath());
            return modelo;
        }
 
        try {
           FileReader fr = new FileReader(studentFile);
           BufferedReader br = new BufferedReader(fr);
           String read;
            while ((read = br.readLine()) != null) {

                modelo.addElement(read);
            }
            fr.close();
            br.close();
        } catch (IOException e) {
            System.err.println("Error al leer el archivo");
        }
 
        return modelo;
    }
     

public static void eliminar(String nombre, String curso) throws IOException {
        if (nombre != null) {
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + curso);
            if(carpetaCurso.exists()){
       
            File archivoCurso = new File(Main.rutaArchivo + File.separator + curso + File.separator + "alumnos.txt");
            File archivoTemporal = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCurso));
             BufferedWriter bw = new BufferedWriter(new FileWriter(archivoTemporal))) {
            
            String linea;
            boolean borrado = false;
            while ((linea = br.readLine()) != null) {
                if (!linea.equals(nombre)) {
                    bw.write(linea);
                    bw.newLine();
                } else {
                    borrado = true;
                }
            }
            
            
        } catch (IOException e) {
            
        }
        
        archivoCurso.delete();
        archivoTemporal.renameTo(archivoCurso);
    }
            
            }
             
        }
public static int buscar(String nombre, String curso) throws IOException {
       int indice_f = -1; 
    if (nombre != null) {
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + curso);
            if(carpetaCurso.exists()){
       
            File archivoCurso = new File(Main.rutaArchivo + File.separator + curso + File.separator + "alumnos.txt");
         

        try (BufferedReader br = new BufferedReader(new FileReader(archivoCurso))) {
        String linea;
        int indice = 0;
        while ((linea = br.readLine()) != null) {
            if (linea.endsWith(nombre)) {
                indice_f= indice; 
            }
            indice++;
        }
    } catch (IOException e) {
        
    }
     
}
        
        
    }
        return indice_f;    
            }
            
        

public static void editar(Alumne alumne, String curso, String Dni) throws IOException {
      int indice_f=-1;   
    if(alumne.getNombre()!= null && alumne.getApellido()!= null && alumne.getEdad()!= 0 && alumne.getDni()!= null){
         File archivoCurso = new File(Main.rutaArchivo + File.separator + curso + File.separator + "alumnos.txt");
         Path ruta = Paths.get(Main.rutaArchivo + File.separator + curso + File.separator + "alumnos.txt");
     try (BufferedReader br = new BufferedReader(new FileReader(archivoCurso))) {
        String linea;
        int indice = 0;
        while ((linea = br.readLine()) != null) {
            if (linea.endsWith(Dni)) {
                indice_f= indice; 
            }
            indice++;
        }
    } catch (IOException e) {
        
    }
    
    
     
     
     
     
     
     try {
            // 1. Leer todas las líneas del archivo
            List<String> lineas = Files.readAllLines(ruta);

            // 2. Verificar que la línea existe y modificarla
            if (indice_f < lineas.size()) {
                lineas.set(indice_f, alumne.toString());

                // 3. Escribir la lista actualizada de vuelta al archivo
                Files.write(ruta, lineas);
                System.out.println("Archivo actualizado con éxito.");
            } else {
                System.out.println("El número de línea excede el tamaño del archivo.");
            }

        } catch (IOException e) {
            System.err.println("Error al procesar el archivo: " + e.getMessage());
        }
    
    
    
    
    }
    }    
 private static boolean existeDni(String dni, File archivoCurso) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivoCurso))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.endsWith(dni)) return true;
            }
        } catch (IOException e) { return false; }
        return false;
    }
}

    

