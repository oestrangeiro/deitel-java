package com.javaDeitel.ArrayEArraysLists;

// Página 203

public class EnhancedFor {
	
	public static void main(String[] args) {
		int[] array = {2, 3, 6, 6, 5, 9, 8};
		int total = 0;

		for(int n : array) {
			total += n;
		}
		
		System.out.println("Elementos do array:");
		for(int e : array) {
			System.out.printf("  %d ", e);
		}
		System.out.printf("\n");
		
		System.out.println("Soma dos elementos do array: " + total);
	}

}
