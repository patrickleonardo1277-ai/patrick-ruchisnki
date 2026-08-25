public class Exerc10 {

    public static boolean verificarLimites(int numero, int minimo, int maximo){
        if(numero>=minimo && numero<=maximo){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String[] args){
        int numero = 80;
        int minimo = 70;
        int maximo = 100;

        if(verificarLimites(numero, minimo, maximo)){
            System.out.println(numero + "Está dentro dos parametros.");
        }else {
            System.out.println(numero + "Está fora dos parametros.");
        }
    }
}
