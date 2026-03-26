/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controller;

import Vista.Cursos;
import java.io.File;
import Main.Main;
import java.io.IOException;
import Vista.Pantalla;
import java.io.BufferedReader;
import java.io.FileReader;

/**
 *
 * @author rugi2
 */
public class ControladorCursos {

    /**
     * @param args the command line arguments
     */
    public static String Nombre;
    public static void main(String[] args) {
        // TODO code application logic here
    }

    public static void añadir(String nombre) throws IOException {
        if (nombre != null) {
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + nombre);
            if (carpetaCurso.exists()) {

            } else {
                carpetaCurso.mkdir();
                File archivoCurso = new File(Main.rutaArchivo + File.separator + nombre + File.separator + "alumnos.txt");
                archivoCurso.createNewFile();

            }
        }
    }
    public static void eliminar(String nombre) throws IOException {
        if (nombre != null) {
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + nombre);
            if(carpetaCurso.exists()){
       
            File archivoCurso = new File(Main.rutaArchivo + File.separator + nombre + File.separator + "alumnos.txt");
            archivoCurso.delete();
        
            carpetaCurso.delete();
            
            }
            
        }
    }
    public static void abrir(String nombre) throws IOException {
        if (nombre != null) {
            ControladorCursos.Nombre= nombre;
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + nombre);
            if(carpetaCurso.exists()){
       
            java.awt.EventQueue.invokeLater(() -> {
            new Pantalla().setVisible(true);
            
            });
            
            }
            
        }
    }
    public static String conseguir(){    
    return Nombre;
    }
   public static int contar(String nombre) throws IOException {
        int indice_f = 0;
       if (nombre != null) {
            File carpetaCurso = new File(Main.rutaArchivo + File.separator + nombre);
            if(carpetaCurso.exists()){
       
            File archivoCurso = new File(Main.rutaArchivo + File.separator + nombre + File.separator + "alumnos.txt");
            try (BufferedReader br = new BufferedReader(new FileReader(archivoCurso))) {
        String linea;
        int indice = 0;
        while ((linea = br.readLine()) != null) {
            indice++;
        }
        indice_f=indice;
    } catch (IOException e) {
        
    }
            
            }
            
        }
       return indice_f;
    } 
    
    
}
