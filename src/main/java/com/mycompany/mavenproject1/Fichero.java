/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author johan
 */
public class Fichero {
    
   private static final String fichero = "registro.txt";

   public static void escrituraArchivo(ArrayList<Alumno> alumnos) {
       try {
           FileWriter fw = new FileWriter(fichero);
           BufferedWriter bw = new BufferedWriter(fw);
            
           for (Alumno alumno : alumnos) {
                bw.write(alumno.toFileFormat());
           }            
           bw.close();           
           System.out.println("Datos guardados");
            
       } catch (IOException e) {
           System.out.println("Error al escribir" + e.getMessage());
       }
    }
   
    public static ArrayList<Alumno> leerArchivo() {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        
        try {
            FileReader fr = new FileReader(fichero);
            BufferedReader br = new BufferedReader(fr);
            String linea;
            
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    String[] datos = linea.split("\t");
                    if (datos.length == 5) {
                        Alumno alumno = new Alumno(
                            datos[0].trim(),
                            datos[1].trim(),
                            Integer.parseInt(datos[2].trim()),
                            datos[3].trim(),
                            datos[4].trim()
                        );
                        alumnos.add(alumno);
                    }
                }
            }
            
            br.close();
            System.out.println("Datos cargados: " + alumnos.size() + " alumno(s)");
            
        } catch (IOException e) {
            System.out.println("El archivo no existe");
        }
        
        return alumnos;
    }          
}
