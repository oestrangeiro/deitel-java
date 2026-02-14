package com.javaDeitel.ArrayEArraysLists;

// Estudo sobre passagem por referência e por valor
// Página 204

public class PassArray {

	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4};
		
		System.out.println("Efeitos de passar um array por referência:");
		System.out.println("Os valores contidos originalmente no array são:");
		
		for(int value : a) {
			System.out.printf(" %d ", value);
		}
		
		System.out.println();
		
		modifyArray(a);
		
		System.out.println("Valores no array depois do método 'modifyArray': ");
		
		for(int value : a) {
			System.out.printf(" %d ", value);
		}
		
		System.out.println();
		
		modifyElementInArray(a[2]);
		
		System.out.println("Elementos presentes no array: ");
		for(int value : a) {
			System.out.printf(" %d ", value);
		}
		
	}
	
	// método para modificar os valores no array
	private static void modifyArray(int[] a) {
		for(int i = 0; i < a.length; i++) {
			a[i] *= a[i];
		}
	}
	
	// método para modificar apenas um dado elemento do array
	private static void modifyElementInArray(int e) {
		
		System.out.println("Elemento informado: " + e);
		
		e *= e;
		
		System.out.println("Elemento após a modificação: " + e);
	}

}
