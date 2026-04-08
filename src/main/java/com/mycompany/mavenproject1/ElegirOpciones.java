/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

import java.util.Scanner;

/**
 *
 * @author johan
 */
public class ElegirOpciones {
        public static int askForNumberBetween(int min, int max, String msg) {
        Scanner sc = new Scanner (System.in);
        int opc;
        do{
            System.out.println(msg);
            opc = sc.nextInt();
            sc.nextLine();
        }while(opc < min || opc > max);
        return opc;
    }
}
