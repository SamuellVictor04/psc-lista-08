import java.util.Scanner;

public class Exercicio03 {
    public static int somar(int a, int b, int c){
        return a + b + c;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = input.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = input.nextInt();

        System.out.print("Digite o terceiro número: ");
        int num3 = input.nextInt();

        int soma = somar(num1, num2, num3);
        System.out.println("A soma é: " + soma);

        input.close();
    }
}
