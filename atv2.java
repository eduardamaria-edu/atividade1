import java.util.Scanner;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        // Cria um objeto Scanner para ler entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário que insira a temperatura em Celsius
        System.out.print("Digite a temperatura em graus Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Calcula a temperatura em Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Calcula a temperatura em Kelvin
        double kelvin = celsius + 273.15;

        // Exibe os resultados de forma clara
        System.out.println("Temperatura original em Celsius: " + celsius + "°C");
        System.out.println("Convertido para Fahrenheit: " + fahrenheit + "°F");
        System.out.println("Convertido para Kelvin: " + kelvin + " K");

        // Fecha o scanner
        scanner.close();
    }
}