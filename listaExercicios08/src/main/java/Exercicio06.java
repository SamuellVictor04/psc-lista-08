import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a hora: ");
        int hora = input.nextInt();

        System.out.print("Digite os minutos: ");
        int minutos = input.nextInt();

        LocalTime hora24 = LocalTime.of(hora, minutos);

        DateTimeFormatter formato12h = DateTimeFormatter.ofPattern("h:mm a");

        String hora12 = hora24.format(formato12h);
        System.out.println("Hora convertida: " + hora12);

        input.close();

    }
}
