package mipaquete;

import java.util.Scanner;

public class Practica0{
    static Scanner input=new Scanner(System.in);

    static void run(){
        String nombre;
        System.out.println("Proporciona tu nombre: ");
        nombre= input.nextLine();
        System.out.println("Bienvenid@s al curso de Estructura de Datos :D\n", nombre);
    }

    public static void main(String args[]){
        run();
    }

}