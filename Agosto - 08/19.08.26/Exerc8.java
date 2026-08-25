import java.util.Scanner;

public class Exerc8 {

    public static double calcularMedia(double nota1, double nota2, double nota3){
        double media = (nota1 + nota2 + nota3)/3;
        if(nota1 < 0 || nota1 > 10 || nota2 < 0 || nota2 > 10 || nota3 < 0 || nota3 > 10){
            return 0;
        }
        return media;
    }

    public static void main(String[] args){

        Scanner leitor = new Scanner(System.in);
        System.out.println("Informe a primiera nota:");
        double nota1 = leitor.nextDouble();
        System.out.println("Informe a segunda nota:");
        double nota2 = leitor.nextDouble();
        System.out.println("Informe a terceira nota:");
        double nota3 = leitor.nextDouble();

        double resultado = calcularMedia(nota1, nota2, nota3);
        System.out.println("Média é : " + resultado);
    }
}
