/*
 * Exercicio de Recursividade, determinação de posição na série de Fibonacci
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class FibonacciController {

	public FibonacciController() {
		super();
	}

	public int calcularFibonacci(int n) {
		
		// ---------------------------------------------------------------------
		// CONDIÇÃO DE PARADA:
		// A série de Fibonacci tem como base os dois primeiros termos iguais a 1.
		// Portanto, se a posição (n) solicitada for a 1ª ou a 2ª, não há 
		// cálculo a fazer: a recursão para e retorna o valor 1 diretamente.
		// ---------------------------------------------------------------------
		if (n == 1 || n == 2) {
			return 1;
		} 
		
		// ---------------------------------------------------------------------
		// RELAÇÃO DE CHAMADA DOS PASSOS:
		// Para qualquer posição a partir da 3ª, o valor do termo atual é a 
		// soma exata dos dois termos imediatamente anteriores a ele.
		// Sendo assim, a função chama a si mesma para a posição (n - 1) e 
		// soma o resultado com outra chamada para a posição (n - 2).
		// ---------------------------------------------------------------------
		else {
			return calcularFibonacci(n - 1) + calcularFibonacci(n - 2);
		}
	}
}