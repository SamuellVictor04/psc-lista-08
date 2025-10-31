import java.util.Scanner;

public class Exercicio02 {

    public static void valorN(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Informe um valor inteiro para n: ");
        int n = input.nextInt();

        valorN(n);

        input.close();
    }
}
