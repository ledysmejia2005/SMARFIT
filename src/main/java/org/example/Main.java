package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Membresia SMARFIT🏋️👯‍♀️");
        System.out.println("----------------------");
        //objetivo: crear un software que permita
        //el ingreso de un usuario con nombre y contraseña
        //que solo permita hasta 3 intentos
        //y si no logra ingresar correctamente lo bloquee

        //1. simulando los datos de BD
        String nombreGuardadoBD="ledys2005";
        String contraseñaGuardadaBD="123456789m";

        //2. Capturando los datos del usuario:

        //3. comparar si los datos coinciden o no

        //4. contador de opciones(intentos)
        Integer contador=0;
        while (contador<3){
            Scanner leerTeclado= new Scanner(System.in);
            System.out.println("1. digita tu usuario👱‍♀️: ");
            String nombreDigitado=leerTeclado.nextLine();
            System.out.println("2. Digita tu contraseña🔐: ");
            String contraseñaDigitada=leerTeclado.nextLine();
            if(nombreGuardadoBD.equals(nombreDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)) {
                System.out.println("BIENVENIDO");
                break;
            }else {
                System.out.println("Corazón no puedes entrar");
                contador++;

            }

        }



    }
}