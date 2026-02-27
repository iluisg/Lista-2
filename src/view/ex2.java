//2. Criar uma função recursiva que receba o dividendo e o divisor de uma operação de divisão e, por
//subtrações, exiba o resto da divisão. Os números de entrada devem ser números inteiros.

package view;

import java.util.Scanner;

public class ex2 {

	public static void main (String[]args){
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Digite o dividendo: ");
		int dividendo = entrada.nextInt();
		
		System.out.print("Digite o divisor: ");
        	int divisor = entrada.nextInt();
		
		if(divisor==0){
			System.out.println("Divisão por zero não é permitida");
		}
		else{
			System.out.println("O resto da divisão entre " + dividendo + " e " + divisor + " é: " +  resto(dividendo, divisor));
		}
		entrada.close();
	}

	public static int resto(int x, int y){
		//CONDIÇÃO DE PARADA: Quando o dividendo(x) for menor que o divisor(y), não conseguimos mais 
        	// subtrair o divisor dele. O valor que sobrou no dividendo é o resto
		if (x<y){
			return x;
		}
		else{
		//relação de chamada: enquanto o dividendo for maior ou igual ao divisor, subtrará o divisor
		//do dividendo e chama-se a função novamente com este valor
		
			return resto(x-y,y);
		}
	}
}