package vetores_matrizes;

import java.util.Scanner;

public class Exercicio01Vetor {

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        
        // Vetor fornecido no enunciado
        int vetor[] = {2, 5, 1, 3, 4, 9, 7, 8, 10, 6};
        int numeroProcurado, posicao = -1;

        System.out.println("Digite o número que você deseja encontrar: ");
        numeroProcurado = leia.nextInt();

        // Lógica de busca
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == numeroProcurado) {
                posicao = i;
            }
        }

        // Verificação final
        if (posicao != -1) {
            System.out.println("O número " + numeroProcurado + " está localizado na posição: " + posicao);
        } else {
            System.out.println("O número " + numeroProcurado + " não foi encontrado!");
        }
        
        leia.close();
    }
}