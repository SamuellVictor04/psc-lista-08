import java.util.Scanner;

public class Exercicio04 {

    public static String vogal(char n) {
        n = Character.toUpperCase(n);
        if (n == 'A' || n == 'E' || n == 'I' || n == 'O' || n == 'U'){
            return "Essa letra é uma vogal!";

        } else {
           return "Essa letra é uma consoante!";

        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite uma unica Letra: ");
        char n = input.next().charAt(0);

        System.out.println(vogal(n));

        input.close();
    }
}
