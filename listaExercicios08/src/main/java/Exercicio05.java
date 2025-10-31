import java.util.Scanner;

public class Exercicio05 {
    public static double somaImposto(double taxaImposto, double custo) {
        double custoFinal = custo + (custo * taxaImposto / 100);
        return custoFinal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o valor do custo do produto: ");
        double custo = input.nextDouble();

        System.out.println("Digite a taxa de imposto (%): ");
        double taxaImposto = input.nextDouble();

        double custoComImposto = somaImposto(taxaImposto, custo);
        System.out.printf("O custo do produto com imposto é: %.2f%n", custoComImposto);

        input.close();
    }
}
