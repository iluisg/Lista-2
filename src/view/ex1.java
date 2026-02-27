//1. Criar uma função recursiva que receba 2 valores A e B e, por somas, apresente o resultado da
//multiplicação de A por B. Os números de entrada devem ser números inteiros.


package view;

import java.util.Scanner;

public class ex1 {

    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o primeiro número (A): ");
        int a = entrada.nextInt();

        System.out.print("Digite o segundo número (B): ");
        int b = entrada.nextInt();

        System.out.println("O produto de " + a + " x " + b + " é igual a: " + mult(a, b));

        entrada.close();
    }

    public static int mult(int x, int y){
    	//ajuste se para y for um número eventual número negativo, 
    	//inverterá os sinais para que a recursão diminua y até 0
        if (y < 0){
            return -mult(x, -y);
        }
        //condição de parada: quando y chegar a 0 encerrará a sequência de somas
        if (y == 0){
            return 0;
        //relação de chamada:  soma-se x ao resultado da multiplicação de x por y-1
        } 
        else {
            return x + mult(x, y - 1);
        }
    }
}