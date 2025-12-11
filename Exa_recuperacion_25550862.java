/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exa_recuperacion_25550862;

import java.util.Scanner;

/**
 *
 * @author leona
 */
public class Exa_recuperacion_25550862 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);

       
        String[] palabra = {"ahorcado"};
        String palabra = palabra[(int) (Math.random() (palabra.length)];

        
        char[] oculto = new char[palabra.length()];
        for (int i = 0; i < oculto.length; i++) {
            oculto[i] = '_';
        }

        int intentos = 6; 
        boolean ganado = false;

        System.out.println("=== JUEGO DEL AHORCADO ===");

        while (intentos > 0 && !ganado) {

            System.out.println("\nPalabra: ");
            for (char c : oculto) {
                System.out.print(c + " ");
            }

            System.out.println("\nIntentos restantes: " + intentos);
            System.out.print("Ingresa una letra: ");
            char letra = captu.next().toLowerCase().charAt(0);

            boolean acierto = false;

            
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra) {
                    oculto[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                intentos--;
                System.out.println("fallaste, la letra no está en la palabra.");
            } else {
                System.out.println("acertaste, la letra está en la palabra.");
            }

           
            ganado = true;
            for (char c : oculto) {
                if (c == '_') {
                    ganado = false;
                    break;
                }
            }
        }

        if (ganado) {
            System.out.println("¡Felicidades! Adivinaste la palabra: " + palabra);
        } else {
            System.out.println("¡Perdiste! La palabra era: " + palabra);
        }
    }
}
