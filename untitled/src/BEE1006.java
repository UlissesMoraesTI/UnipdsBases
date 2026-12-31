import java.util.Scanner;

public class BEE1006 {
    static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        double A, B, C, Media;

        // Entrada
        A = teclado.nextDouble();
        B = teclado.nextDouble();
        C = teclado.nextDouble();

        // Processamento
        Media = (A * 2 + B * 3 + C * 5) / 10.0;

        // Saída
        System.out.printf("MEDIA = %.1f\n", + Media);

        teclado.close();
    }
}
