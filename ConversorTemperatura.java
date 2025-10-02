import java.util.Scanner;

        public class ConversorTemperatura {

            public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.println("--- Conversor de Temperaturas ---");
                System.out.print("Digite a temperatura em graus Celsius (°C): ");

                double celsius = scanner.nextDouble();

                double fahrenheit = (celsius * 9.0/5.0) + 32.0;
                double kelvin = celsius + 273.15;

                System.out.println("\n--- Resultados da Conversão ---");


                System.out.println("Temperatura em Celsius: " +  celsius);
                System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
                System.out.println("Temperatura em Kelvin: " + kelvin);

                System.out.println("\nConversão concluída!");
            }
        }

