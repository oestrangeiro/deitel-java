/*
 * Estudo sobre arrays e arrays lists
*/
package com.javaDeitel.ArrayEArraysLists;

public class Main {

	public static void main(String[] args) {
		// Declaração de uma variável do tipo array
		int[] c = new int[10];
		
		// Podemos criar vários arrays em uma única declaração
		int[] b = new int[2], x = new int[3]; // Mas a legibilidade é uma bosta!!
		
		
		int[] array0 = new int[10];
		
		// Ultilizando um inicializador de array
		int[] array = {3, 6, 99, 5, 42, 88, 58, 66, 32, 1};
		
		System.out.println("ARRAY1: ");
		System.out.println("Index\tValue");
		
		for(int counter = 0; counter < array.length; counter++) {
			System.out.println(counter + 1 + "\t" + array[ counter ]);
		}
		System.out.println("=====================");
		
		final int ARRAY_LENGTH = 15; // Declaração de uma constante
		final int SEED = 4;
		int[] betNumbers = new int[ ARRAY_LENGTH ]; 
		
		// calcula o valor de cada elemento do array
		for(int idx = 0; idx < ARRAY_LENGTH; idx++) {
			betNumbers[idx] = (idx * SEED) + (idx + 1);
		}
	
		System.out.println("Bet Numbers: ");
		System.out.println("Index\tValue");
		
		// Gera a saída com o elementos do array betNumbers
		for(int i = 0; i < ARRAY_LENGTH; i++) {
			System.out.println(i + "\t" + betNumbers[i]);
		}
	}

}
