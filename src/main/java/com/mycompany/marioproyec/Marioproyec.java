/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.marioproyec;

import java.util.Scanner;

/**
 *
 * @author carma
 */
public class Marioproyec {

    public static void main(String[] args) {
        int valor1, valor2, resultado;
	    Scanner teclado=new Scanner (System.in);
	   System.out.println("Digite el valor de 1");
	   valor1=teclado.nextInt();
	   System.out.println("Digite el valor de 2");
	   valor2=teclado.nextInt();
	   resultado=valor1+valor2;
	   System.out.println("el resultado es "+resultado);
           
    }
}
