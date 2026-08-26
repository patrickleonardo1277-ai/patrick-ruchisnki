public class Exerc11 {
    public static int maior(int[] vetor) {
        int maior = vetor[0];

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }
        return maior;
    }

    public static int menor(int[] vetor) {
        int menor = vetor[0];

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }
        return menor;
    }

    public static double media(int[] vetor) {
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma = soma + vetor[i];
        }

        return (double) soma / vetor.length;
    }

    public static void main(String[] args) {
        int[] numeros = {10,40,70,5,15};
        System.out.println("Maior é " + maior(numeros));
        System.out.println("Menor é " + menor(numeros));
        System.out.println("Média é " + media(numeros));
    }
}
