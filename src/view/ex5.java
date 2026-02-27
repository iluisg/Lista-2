//5. O máximo divisor comum (MDC ou M.D.C) corresponde ao produto dos divisores comuns entre dois ou
//mais números inteiros. Para calcular o máximo divisor comum (MDC) entre números, devemos realizar a
//fatoração por meio da decomposição em fatores primos dos números indicados.
//Para exemplificar, vamos calcular através da fatoração o MDC do 20 e 24:
//Para saber o MDC dos números, devemos olhar à direita da fatoração e ver quais números dividiram,
//simultaneamente, nas duas colunas e multiplicá-los.
//Assim, pela fatoração podemos concluir que o 4 (2 x 2) é o maior número que divide ambos e, portanto,
//é o máximo divisor comum de 20 e 24.

//O máximo divisor comum (MDC) de dois números inteiros x e y pode ser calculado usando-se uma
//definição recursiva:
//• MDC(x, y) = MDC(x − y, y), se x > y
//• MDC(x,y) = MDC(y,x)
//• MDC(x,x) = x
//Fazer uma função recursiva que receba 2 números inteiros positivos e apresente o MDC desses números.

package view;

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite o primeiro número (x): ");
	    int x = entrada.nextInt();
		
		System.out.print("Digite o segundo número (y): ");
        int y = entrada.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("MDC(" + x + ", " + y + ") = " + calcularMDC(x, y));
        } 
        else {
            System.out.println("Insira apenas números inteiros positivos.");
        }
        entrada.close();
    }

    public static int calcularMDC(int x, int y) {
        // CONDIÇÃO DE PARADA: Quando os dois números se tornam iguais, encontramos o Máximo Divisor Comum.
        if (x == y) {
            return x;
        }

        // RELAÇÃO DE CHAMADA DOS PASSOS:
        // Se x > y, calculamos MDC(x - y, y). Reduzimos o problema subtraindo o menor do maior.
        else if (x > y) {
            return calcularMDC(x - y, y);
        } 
        
        //  MDC(x, y) = MDC(y, x). 
        // Se x < y, inverte-se a posição para que na próxima chamada ele caia na Regra 1.
        else {
            return calcularMDC(y, x);
        }
    }
}