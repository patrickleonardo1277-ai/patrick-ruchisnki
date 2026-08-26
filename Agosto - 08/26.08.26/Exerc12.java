public class Exerc12 {

    public static char verificarPalavra (String palavra){

        if (palavra.length() % 2==0){
            return palavra.charAt(0);
        }else {
            return palavra.charAt(1);
        }
    }

    public static void main(String[] args) {

        System.out.println();
    }
}
