import java.util.Scanner;

public class temperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Entrada da temperatura em Celsius
        System.out.println("Digite a Temperatura em Celsius");
        double Celsius = scanner.nextDouble();

        //Conversão para Fahrenheit

        double Fahrenheit = (Celsius * 9/5)+32;
        double Kelvin = Celsius + 273.15;

        //Saída
        System.out.println ("Resultado!");

        System.out.printf("Temperatura em Celsius:%.2f%n°C%n", Celsius);
        System.out.printf("Temperatura em Fahrenheit:%.2f%n°F%n", Fahrenheit);
        System.out.printf("Temperatura em Kelvin:%.2f%n°K%n", Kelvin);
        scanner.close();

    }


}
