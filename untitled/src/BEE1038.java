import java.util.Scanner;

public class BEE1038 {
    public static void main(String[] args) {

        int cod = 0;
        int qtd = 0;
        double vlr = 0.0;

        //entrada
        Scanner teclado = new Scanner(System.in);
        cod = teclado.nextInt();
        qtd = teclado.nextInt();

        //processamento
        if (cod == 1) {
            vlr = qtd * 4.00;
        } else if (cod == 2) {
            vlr = qtd * 4.50;
        } else if (cod == 3) {
            vlr = qtd * 5.00;
        } else if (cod == 4) {
            vlr = qtd * 2.00;
        } else if (cod == 5) {
            vlr = qtd * 1.50;
        }

        // Saída
        System.out.printf("Total: R$ %.2f\n", + vlr);

        teclado.close();
    }
}
