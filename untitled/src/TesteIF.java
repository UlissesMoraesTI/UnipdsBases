import java.util.Scanner;

public class TesteIF {
    public static void main(String[] args) {

        //entrada
        Scanner teclado = new Scanner(System.in);
        double nota1 = 0;
        double nota2 = 0;
        double media = 0;

        System.out.println("Informe a 1ª. nota: ");
        nota1 = teclado.nextDouble();
        System.out.println("1ª. nota: " + nota1);

        System.out.println("Informe a 2ª. nota: ");
        nota2 = teclado.nextDouble();
        System.out.println("2ª. nota: " + nota2);

        //processamento
        media = (nota1 + nota2) / 2;

        // Saída
        if (media >= 7) {
            System.out.printf("Aprovado com média: %.1f\n", + media);
        } else if (media >=5 && media < 7) {
            System.out.printf("Em recuperação com média: %.1f\n", + media);
        } else {
            System.out.printf("Reprovado com média: %.1f \n", + media);
        }
        teclado.close();
    }
}
