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
        do{
        System.out.println("+++++++++++++Calculadora de Matrices+++++++++++++++");
        System.out.println("1. 2C-5A");
        System.out.println("2. 2A-3B+4C");
        System.out.println("1. 7C-B+2A");
        System.out.println("4. Salir");
        opc=sc.nextInt();
        switch (opc) {
                case 1: {
                    System.out.println("2C-5A");
                    opcion1();
                    break;
                }
                case 2: {
                    System.out.println("2A-3B+4C");
                    opcion2();
                    break;
                }
                case 3: {
                    System.out.println("7C-B+2A");
                    break;
                }
                case 4: {
                    break;
                }
                default:{
                    System.out.println("Revisar la opcion");
                }
        }
        }while(opc!=4);
    }  
    public static void opcion1(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][2];
        int [][]C=new int[3][2];
        int [][]R=new int[3][2];   
        int i,j;
        System.out.println("Ingrese valores del Matriz C");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                C[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            for(j=0;j<4;j++){
                R[i][j]=2*C[i][j]-5*A[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
            System.out.println();
        }
}
    public static void opcion2(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][2];
        int [][]B=new int[3][2];
        int [][]C=new int[3][2];
        int [][]R=new int[3][2];   
        int i,j;
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz B");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                B[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz C");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                C[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                R[i][j]=2*A[i][j]-3*B[i][j]+4*C[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
            System.out.println();
        }
}
    public static void opcion3(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][2];
        int [][]B=new int[3][2];
        int [][]C=new int[3][2];
        int [][]R=new int[3][2];   
        int i,j;
        System.out.println("Ingrese valores del Matriz C 7C-B+2A");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                C[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz B");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                B[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
                R[i][j]=7*C[i][j]-B[i][j]+2*A[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
            System.out.println();
        }
    }
}