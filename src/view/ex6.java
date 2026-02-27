//6. Faça uma função recursiva que, dado um vetor, inverta seus valores (O valor que está na posição zero
//troca de lugar com o valor que está na última posição, o valor que está na posição um troca de lugar com
//o valor que está na penúltima posição e assim por diante). Testar com um vetor de 10 e um de 11 posições.


package view;

public class ex6{

    public static void main(String[] args) {
        // Teste com 10 posições
        int[] vetor10 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        // Teste com 11 posições
        int[] vetor11 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};

        System.out.println("Vetor 10 original: " + exibir(vetor10));
        inverter(vetor10, 0, vetor10.length - 1);
        System.out.println("Vetor 10 invertido: " + exibir(vetor10));

        System.out.println("\nVetor 11 original: " + exibir(vetor11));
        inverter(vetor11, 0, vetor11.length - 1);
        System.out.println("Vetor 11 invertido: " + exibir(vetor11));
    }

    public static void inverter(int[] vetor, int esquerda, int direita) {
        // CONDIÇÃO DE PARADA:Quando o índice da esquerda for maior ou igual ao da direita,
        // significa que os índices se cruzaram ou se encontraram no meio.
        // Não há mais trocas a fazer.
        if (esquerda >= direita) {
            return;
        }

        
        int temp = vetor[esquerda];
        vetor[esquerda] = vetor[direita];
        vetor[direita] = temp;

        // RELAÇÃO DE CHAMADA DOS PASSOS:
        // Chamamos a função novamente movendo o índice da esquerda para frente (+1)
        // e o índice da direita para trás (-1).
        inverter(vetor, esquerda + 1, direita - 1);
    }

    // Método auxiliar apenas para imprimir o vetor formatado
    public static String exibir(int[] v) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < v.length; i++) {
            sb.append(v[i]).append(i == v.length - 1 ? "" : ", ");
        }
        return sb.append("]").toString();
    }
}