/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_resuelto_17;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio_resuelto_17 {

    public static void main(String[] args) {
        double radio, longitud_circunferencia, area_circulo;

        Scanner scanner = new Scanner(System.in); // lectura de la entrada del teclado

        System.out.println("Ingresa un número para el radio:");
        radio = scanner.nextDouble();

        longitud_circunferencia = Calculos.calcular_longitud_circunferencia(radio);
        area_circulo = Calculos.calcular_area_circulo(radio);

        System.out.println("Longitud de la circunferencia: " + longitud_circunferencia);
        System.out.println("Área del círculo: " + area_circulo);

        scanner.close(); // cerrar el scanner
    }
}

