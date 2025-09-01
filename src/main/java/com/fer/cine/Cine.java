/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.fer.cine;

import java.util.Scanner;

/**
 *
 * @author santi
 */
public class Cine {

    public static void main(String[] args) {

        Integer[][] salaCine1 = new Integer[10][12];
        Integer[][] salaCine2 = new Integer[10][12];
        Integer[][] salaCine3 = new Integer[10][12];

        Integer opcionMenu = 0;
        Integer opcionSala = 0;
        Integer opcionFila = 0;
        Integer opcionColumna = 0;

        for (Integer x = 0; x < 10; x++) {
            for (Integer y = 0; y < 12; y++) {
                salaCine1[x][y] = 0;
                salaCine2[x][y] = 0;
                salaCine3[x][y] = 0;
            }
        }

        do {
            Scanner scanner = new Scanner(System.in);
            System.out.println("escoja la opcion que desee: ");
            System.out.println("1. Reservar sala y silla");
            System.out.println("2. Cancelar reserva");
            System.out.println("3 Mostrar mapa de una sala ");
            System.out.println("4. Mostrar estadísticas");
            System.out.println("5. Salir");
            opcionMenu = scanner.nextInt();

            if (opcionMenu == 1) {
                System.out.println("escogio la opcion 1, escoja la sala y la posicion de la silla");
                System.out.println("puede escoger la sala 1,2 o 3. ");
                opcionSala = scanner.nextInt();
                System.out.println("digite la fila en un rango de 10");
                opcionFila = scanner.nextInt();
                System.out.println("digite la columna en un rango de 12");
                opcionColumna = scanner.nextInt();
                if (opcionSala == 1) {
                    if (salaCine1[opcionFila - 1][opcionColumna - 1] == 0) {
                        salaCine1[opcionFila - 1][opcionColumna - 1] = 1;
                        System.out.println("ha reservado la silla exitosamente");
                    } else {
                        System.out.println("la silla ya ha sido reservada");
                    }
                }
                if (opcionSala == 2) {
                    if (salaCine2[opcionFila - 1][opcionColumna - 1] == 0) {
                        salaCine2[opcionFila - 1][opcionColumna - 1] = 1;
                        System.out.println("ha reservado la silla exitosamente");
                    } else {
                        System.out.println("la silla ya ha sido reservada");
                    }
                }
                if (opcionSala == 3) {
                    if (salaCine3[opcionFila - 1][opcionColumna - 1] == 0) {
                        salaCine3[opcionFila - 1][opcionColumna - 1] = 1;
                        System.out.println("ha reservado la silla exitosamente");
                    } else {
                        System.out.println("la silla ya ha sido reservada");
                    }
                }

            }
            if (opcionMenu == 2) {
                System.out.println("escoja la reserva a cancelar escogiendo la sala, fila y columna");
                System.out.println("puede escoger la sala 1,2 o 3. ");
                opcionSala = scanner.nextInt();
                System.out.println("digite la fila en un rango de 10");
                opcionFila = scanner.nextInt();
                System.out.println("digite la columna en un rango de 12");
                opcionColumna = scanner.nextInt();

                if (opcionSala == 1) {
                    if (salaCine1[opcionFila - 1][opcionColumna - 1] == 1) {
                        salaCine1[opcionFila - 1][opcionColumna - 1] = 0;
                        System.out.println("la reserva se ha cancelado exitosamente");
                    } else {
                        System.out.println("no existe reserva");
                    }
                }
                if (opcionSala == 2) {
                    if (salaCine2[opcionFila - 1][opcionColumna - 1] == 1) {
                        salaCine2[opcionFila - 1][opcionColumna - 1] = 0;
                        System.out.println("la reserva se ha cancelado exitosamente");
                    } else {
                        System.out.println("no existe reserva");
                    }
                }
                if (opcionSala == 3) {
                    if (salaCine3[opcionFila - 1][opcionColumna - 1] == 1) {
                        salaCine3[opcionFila - 1][opcionColumna - 1] = 0;
                        System.out.println("la reserva se ha cancelado exitosamente");
                    } else {
                        System.out.println("no existe reserva");
                    }
                }
            }
            if (opcionMenu == 3) {
                System.out.println("digite la sala de la cual quiera ver el mapa");
                opcionSala = scanner.nextInt();

                if (opcionSala == 1) {
                    for (int x = 0; x < 10; x++) {
                        String fila="";
                        for (int y = 0; y < 12; y++) {
                            fila=fila+salaCine1[x][y] +" " ;                           
                        }
                         System.out.println(fila);
                    }
                }
                if (opcionSala == 2) {
                    for (int x = 0; x < 10; x++) {
                        for (int y = 0; y < 12; y++) {
                            System.out.println(salaCine2[x][y]);
                        }
                    }
                }
                if (opcionSala == 3) {
                    for (int x = 0; x < 10; x++) {
                        for (int y = 0; y < 12; y++) {
                            System.out.println(salaCine3[x][y]);
                        }
                    }
                }

            }
            if (opcionMenu == 4) {
                /* */
            }
            if (opcionMenu == 5) {
                System.out.println("saliendo del sistema");
            }
        } while (opcionMenu != 5);

    }
}
