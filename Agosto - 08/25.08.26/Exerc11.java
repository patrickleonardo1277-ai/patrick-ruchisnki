public class Exerc11 {
    public static double maior(double[] vetor) {
        double maior = vetor[0];

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }
        }
        return maior;
    }

    public static double menor(double[] vetor) {
        double menor = vetor[0];

        for (int i = 1; i < vetor.length; i++) {
            if (vetor[i] < menor) {
                menor = vetor[i];
            }
        }
        return menor;
    }

    public static double media(double[] vetor) {
        double soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i];
        }

        return (double) soma / vetor.length;
    }

    public static void main(String[] args) {
        double[] numeros = {10,40,70,5,15};
        System.out.println("Maior é " + maior(numeros));
        System.out.println("Menor é " + menor(numeros));
        System.out.println("Média é " + media(numeros));
    }
}
