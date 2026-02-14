package com.javaDeitel.ArrayEArraysLists;

// Programa de análise de enquete
// Página 198

public class StudentPool {
	
	// TODO: Arrumar código

	public static void main(String[] args) {
		// 1 -- RUIM
		// 2 -- BOM
		// 3 -- ÓTIMO
		
		// Ainda não sei enum em Java
		
		final int BAD  = 1;
		final int GOOD = 2;
		final int VERY_GOOD = 3;
		
		int[] responses = {1, 1, 2};
		int[] frequency = new int[ responses.length ];
		
		for(int answer = 1; answer < responses.length; answer++) {
			frequency[ responses [ answer ] ]++;
		}
		
		// Calcula as porcentagens de cada resposta de enquete
		float[] percentResponses = new float[3];
		
		for(int i = 0; i < frequency.length; i++) {
			switch(i) {
			case BAD: 		{ percentResponses[0]++; }
			case GOOD: 		{ percentResponses[1]++; }
			case VERY_GOOD: { percentResponses[2]++; }
			}
			
		}
		
		for(int i = 0; i < percentResponses.length; i++) {
			percentResponses[i] = ((float) percentResponses[i] / (float) responses.length) * 100;  
		}
		
		System.out.println("RESPOSTA  FREQ. DE VOTOS");
		System.out.println("========================");
		for(int i = 0; i < 3; i++) {
			String percentResponsesFormated =  String.format("%.2f", percentResponses[i]);
			System.out.println((i+1) + "\t  " + frequency[i] + "  (" + percentResponsesFormated + "%)");
		}
		
		System.out.println("========================");
		System.out.println("Total de votos:\t" + responses.length);
		
	}

}
