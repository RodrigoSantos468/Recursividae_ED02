package control;

public class RetornaMenorValorVT {


    public RetornaMenorValorVT() {
    }


    public static int buscarMenor(int[] vetor, int tamanho, int menor) {
        
        
        if (vetor[tamanho] < menor) { //compara o valor do indice  atual com a var menor se menor, a var recebe o valor do indice
            menor = vetor[tamanho];
        }

       
        if (tamanho == 0) {
            // Condição parada
            return menor;
        } 
        
        else {
            // Condição da chamada  de recursividade
            return buscarMenor(vetor, tamanho - 1, menor);
        }
    }
}