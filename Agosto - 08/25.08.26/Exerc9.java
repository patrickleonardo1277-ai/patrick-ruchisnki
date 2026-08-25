public class Exerc9 {

    public static boolean verificarPar (int num){
        if (num %2==0){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String [] args){
        System.out.println(verificarPar(10));
        System.out.println(verificarPar(5));
    }
}
