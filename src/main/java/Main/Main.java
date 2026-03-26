/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package Main;
import java.io.*;
import java.util.*;
import Vista.Cursos;
/**
 *
 * @author rugi2
 */
public class Main {
final public static String rutaArchivo = System.getProperty("user.dir") + File.separator + "src" + File.separator + "datos";
final public static File carpetaDatos = new File(rutaArchivo);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      if(!carpetaDatos.exists()){ 
      carpetaDatos.mkdir();
      }
        
        java.awt.EventQueue.invokeLater(() -> {
            new Cursos().setVisible(true);
        });   
    }
    
}
