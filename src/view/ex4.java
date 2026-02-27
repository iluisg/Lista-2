//4. Faça uma função recursiva que receba um número inteiro positivo ímpar N e retorne o fatorial duplo
//desse número (A entrada deve ser validada fora da função recursiva). O fatorial duplo é definido como o
//produto de todos os números naturais ímpares de 1 até algum número natural ímpar N. Assim, o fatorial
//duplo de 5 é:
//5!!=1*3*5=15

package view;

import java.util.Scanner;

public class ex4{
    public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
	
	System.out.print("Digite um número inteiro positivo ÍMPAR: ");
        int n = entrada.nextInt();

        
        if (n > 0 && n % 2 != 0) {
            System.out.println(n + "!! = " + FatorialDuplo(n));
        } 
        else {
            System.out.println("Erro: O número deve ser positivo e ímpar.");
        }
        entrada.close();
        
    }

    public static int FatorialDuplo(int n) {
        // CONDIÇÃO DE PARADA: Como N é ímpar e a função subtrai de 2 em 2, o menor valor ímpar positivo é 1.
        // Quando n chega a 1, retorna 1 para encerrar as multiplicações.
        if (n <= 1) {
            return 1;
        }

        // RELAÇÃO DE CHAMADA: O fatorial duplo de n é o próprio n multiplicado pelo 
        // fatorial duplo do número ímpar anterior (n - 2) até chegar a 1.
        
        else {
            return n * FatorialDuplo(n - 2);
        }
    }
}