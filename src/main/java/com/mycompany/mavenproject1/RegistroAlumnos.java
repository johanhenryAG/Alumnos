/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import static com.mycompany.mavenproject1.ElegirOpciones.askForNumberBetween;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author johan
 */
public class RegistroAlumnos {
    private Scanner sc;
    private ArrayList<Alumno> alumnos;
    
    public RegistroAlumnos() {
       this.sc = new Scanner(System.in);
       this.alumnos = Fichero.leerArchivo();
    }
    
    public static void main(String[] args) {
        RegistroAlumnos programa = new RegistroAlumnos();
        programa.mostrarMenu();
    }
    
    public void mostrarMenu(){
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    agregarAlumno();
                    break;
                case 2:
                    mostrarListaAlumnos();
                    break;
                case 3:
                    eliminarAlumno();
                    break;
                case 4:
                    buscarAlumno();
                    break;
                case 5:
                    salir();
                    break;       
            }
        }while (opc !=5);
    }
    
public static void registrarAlumno(Alumno a) throws Exception {
    ArrayList<Alumno> alumnos = Fichero.leerArchivo();

    for (Alumno al : alumnos) {
        if (al.getDni().equalsIgnoreCase(a.getDni())) {
            throw new Exception("El DNI ya existe");
        }
    }

    alumnos.add(a);
    Fichero.escrituraArchivo(alumnos);
}
    
    
public void agregarAlumno(){
        
        System.out.print("Ingresa el nombre del alumno: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa el apellido del alumno: ");
        String apellido = sc.nextLine();

        System.out.print("Ingresa la edad del alumno: ");
        int edad = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingresa el curso del alumno: ");
            String curso = sc.nextLine();
            
        System.out.print("Ingresa el DNI del alumno: ");
        String dni = sc.nextLine();
        
        for (Alumno a : alumnos) {
            if (a.getDni().equalsIgnoreCase(dni)) {
            System.out.println("Ya existe un alumno con ese DNI");
            return;
            }
    }       
        
        Alumno nuevoAlumno = new Alumno(nombre, apellido, edad, curso, dni);
        alumnos.add(nuevoAlumno);
        Fichero.escrituraArchivo(alumnos);
        System.out.println("Alumno agregado");
            
}
    
public void mostrarListaAlumnos() {
    if (alumnos.isEmpty()) {
        System.out.println("No hay alumnos registrados");
    } else {
        for (Alumno a : alumnos) {
            System.out.println(a);
        }
    }
}
    
public void buscarAlumno() {
    System.out.print("Introduce el DNI del alumno a buscar: ");
    String dni = sc.nextLine();

    for (Alumno a : alumnos) {
        if (a.getDni().equalsIgnoreCase(dni)) {
            System.out.println("Alumno encontrado:");
            System.out.println(a);
            return;
        }
    }
    System.out.println("Alumno no encontrado");
}
    
public void eliminarAlumno() {
    System.out.print("Introduce el DNI del alumno a eliminar: ");
    String dni = sc.nextLine();

    Alumno eliminado = null;

    for (Alumno a : alumnos) {
        if (a.getDni().equalsIgnoreCase(dni)) {
            eliminado = a;
            break;
        }
    }

    if (eliminado != null) {
        alumnos.remove(eliminado);
        Fichero.escrituraArchivo(alumnos);
        System.out.println("Alumno eliminado");
    } else {
        System.out.println("No se encontró el alumno");
    }
}
    
public void salir() {
        System.exit(0);
}
    
public static void borrarAlumno(Alumno a) throws AlumnoException {
    ArrayList<Alumno> alumnos = Fichero.leerArchivo();
    Alumno encontrado = null;

    for (Alumno al : alumnos) {
        if (al.getDni().equalsIgnoreCase(a.getDni())) {
            encontrado = al;
            break;
        }
    }

    if (encontrado == null) {
        throw new AlumnoException("No se encontró ningún alumno con el DNI: " + a.getDni());
    }

    alumnos.remove(encontrado);
    Fichero.escrituraArchivo(alumnos);
}
   
    public int menu(){
        System.out.println("**REGISTRO DE ALUMNOS**");
        System.out.println("1.Agregar un alumno");
        System.out.println("2.Mostrar lista de alumnos");
        System.out.println("3.Eliminar un alumno");
        System.out.println("4.Buscar un alumno x DNI");
        System.out.println("5.Salir");
        return askForNumberBetween(1, 5, "Elige una opcion: ");
    }
}
