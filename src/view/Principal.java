/*
 * Exercicio de Recursividade, determinação de posição na série de Fibonacci
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.FibonacciController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		FibonacciController ctrl = new FibonacciController();
		
		int posicao;
		
		// O do-while garante a validação da entrada diretamente na Main, 
		// limitando o valor máximo a 20 (e mínimo a 1, pois não há posição 0 ou negativa).
		do {
			posicao = Integer.parseInt(JOptionPane.showInputDialog("Digite a posição da série de Fibonacci (de 1 a 20): "));
		} while (posicao < 1 || posicao > 20);

		// Chamando o método recursivo
		int resultado = ctrl.calcularFibonacci(posicao);
		
		// Exibindo o resultado final
		JOptionPane.showMessageDialog(null, "O valor na posição " + posicao + " da série de Fibonacci é: " + resultado);
	}
}