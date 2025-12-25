package CI.Aula06;

// Biblioteca importada
import java.util.Random;

public class Aula06 {
    public static void main(String[] args) {
        // Objeto da biblioteca Random definido como gerador.
        Random gerador = new Random();

        // Elemento de valor aleatório para o comprimento do vetor.
        int valorAleatorio = gerador.nextInt(10) + 1;

        // Definição do vetor de comprimento aleatório.
        int[] vetor = new int[valorAleatorio];

        // Simples algoritmo para realizar a definição de cada elemento do vetor também de forma aleatória.
        for(int i = 0; i < vetor.length; i++){
            vetor[i] = gerador.nextInt(10) + 1;
        }

        // Uso do método varargs com uma sequência de números aleatórios
        varargs(vetor);

    }

    // Implementação do Varargs em um método
    public static void varargs(int... elementos){
        for(int elemento : elementos){
            System.out.println(elemento);
        }
    }


}
