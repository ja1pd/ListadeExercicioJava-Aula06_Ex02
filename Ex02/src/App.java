import java.util.Scanner;

public class App {

    public static boolean ehPar(int numero){
        return numero % 2 == 0;
    }

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print( "Digite um número: " );
        int num =  scanner.nextInt();

        if(ehPar(num) == true){
            System.out.println("O número " + num + " é par.");
        } else {
            System.out.println("O número " + num + " é ímpar.");
        }

        scanner.close();

    }
}
