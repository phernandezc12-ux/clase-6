/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase6;

import java.util.Scanner;

/**
 *
 * @author Xxped
 */
public class Clase6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc=new Scanner(System.in);
        int opc;
        System.out.println("+++++++++++++Calculadora de Matrices+++++++++++++++");
        System.out.println("1. 2C-5A");
        System.out.println("2. 2A-3B+4C");
        System.out.println("1. 7C-B+2A");
        System.out.println("4. Salir");
        opc=sc.nextInt();
        switch (opc) {
                case 1: {
                    System.out.println("2C-5A");
                    break;
                }
                case 2: {
                    System.out.println("2C-5");
                    break;
                }
                case 3: {
                    System.out.println("2C-");
                    break;
                }
                case 4: {
                    break;
                }
                default:{
                    System.out.println("Revisar la opcion");
                }
        }
    }
    
}
