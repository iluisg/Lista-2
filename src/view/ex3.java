//3. Construir uma função recursiva que receba um vetor e seu tamanho e apresente a quan dade de
//números pares existentes no vetor. Considere que a entrada deve ser, apenas de números naturais
//diferentes de zero.

package view;


public class ex3{
    public static void main(String[] args) {
        // Vetor de exemplo 
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 10}; 
        int tamanho = vetor.length;

        // Chamada da função passando o vetor e o índice do último elemento (tamanho - 1)
        int totalPares = contarPares(vetor, tamanho - 1);
        
        System.out.println("A quantidade de números pares no vetor é: " + totalPares);
    }

    public static int contarPares(int[] vetor, int indice) {
        // CONDIÇÃO DE PARADA:Quando o índice for menor que 0, percorremos todo o vetor. 
        // Retorna 0 para encerrar a contagem sem somar novos valores.
        if (indice < 0) {
            return 0;
        }

        // RELAÇÃO DE CHAMADA DOS PASSOS (Termo n em função do anterior):
        // Verificamos se o elemento no índice atual é par.
        // Se for, somamos 1 ao resultado da próxima chamada recursiva (indice - 1).
        // Se não for, somamos 0 e continuamos a busca no restante do vetor.
        if (vetor[indice] % 2 == 0) {
            return 1 + contarPares(vetor, indice - 1);
        } else {
            return 0 + contarPares(vetor, indice - 1);
        }
    }
}