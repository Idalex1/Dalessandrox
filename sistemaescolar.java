import java.util.Scanner;

public class sistemaescolar {
      public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

          double[] notas = new double[8];

          System.out.println("....Calculadora de Médias Escolares");
          System.out.println("Inserir 8 notas anuais");

          for (int i = 0; i < 8; i++) {
              System.out.print("Digite a " + (i + 1) + "ª nota: ");
              notas[i] = scanner.nextDouble();
          }
          double mediaBimestral1 = (notas[0] + notas[1]) / 2.0;
          double mediaBimestral2 = (notas[2] + notas[3]) / 2.0;
          double mediaBimestral3 = (notas[4] + notas[5]) / 2.0;
          double mediaBimestral4 = (notas[6] + notas[7]) / 2.0;

          double mediaSemestral1 = (mediaBimestral1 + mediaBimestral2) / 2.0;
          double mediaSemestral2 = (mediaBimestral3 + mediaBimestral4) / 2.0;
          double mediaFinal = (mediaSemestral1 + mediaSemestral2) / 2.0;

          System.out.println("\n--- Resultados Finais ---");


          System.out.println("\n1º SEMESTRE");
          System.out.println("1º Bimestre: " +  mediaBimestral1);
          System.out.println("2º Bimestre: " +  mediaBimestral2);
          System.out.println("1º Semestre: " +  mediaSemestral1);
          System.out.println("----------------------");
          System.out.println("2º SEMESTRE");
          System.out.println("3º Bimestre: " +  mediaBimestral3);
          System.out.println("4º Bimestre: " +  mediaBimestral4);
          System.out.println("2º Semestre: " +  mediaSemestral2);
          System.out.println("-----------------------");

          System.out.println("Média Final: " + mediaFinal);

          
      }


}

