package vetores_matrizes;

import java.util.Scanner;

public class Exercicio03Matriz {

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        
        // Declaração da Matriz 3x3 [cite: 43]
        int matriz[][] = new int[3][3];
        int somaPrincipal = 0, somaSecundaria = 0;
        String diagonalPrincipal = "", diagonalSecundaria = "";

        // Entrada de dados: Percorrendo linhas e colunas
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.println("Digite o valor da posição [" + linha + "][" + coluna + "]:");
                matriz[linha][coluna] = leia.nextInt();
            }
        }

        // Lógica para as Diagonais
        for (int i = 0; i < 3; i++) {
            // Diagonal Principal: acontece quando linha e coluna são iguais (0,0), (1,1), (2,2) [cite: 54, 56, 58]
            diagonalPrincipal += matriz[i][i] + " ";
            somaPrincipal += matriz[i][i];

            // Diagonal Secundária: acontece nas posições (0,2), (1,1), (2,0) [cite: 128, 131, 133]
            diagonalSecundaria += matriz[i][2 - i] + " ";
            somaSecundaria += matriz[i][2 - i];
        }

        // Saída de dados conforme o exemplo da atividade [cite: 49, 123]
        System.out.println("\nElementos da Diagonal Principal:");
        System.out.println(diagonalPrincipal);
        
        System.out.println("\nElementos da Diagonal Secundária:");
        System.out.println(diagonalSecundaria);
        
        System.out.println("\nSoma dos Elementos da Diagonal Principal: " + somaPrincipal);
        System.out.println("Soma dos Elementos da Diagonal Secundária: " + somaSecundaria);

        leia.close();
    }
}