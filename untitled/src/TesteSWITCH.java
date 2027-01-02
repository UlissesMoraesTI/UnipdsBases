import java.util.Scanner;

public class TesteSWITCH {
    public static void main(String[] args) {

        int cod = 0;
        int qtd = 0;
        double vlr = 0.0;

        //entrada
        Scanner teclado = new Scanner(System.in);
        cod = teclado.nextInt();
        qtd = teclado.nextInt();

        //processamento
        switch (cod) {
            case 1:
                vlr = qtd * 4.00;
                break;
            case 2:
                vlr = qtd * 4.50;
                break;
            case 3:
                vlr = qtd * 5.00;
                break;
            case 4:
                vlr = qtd * 2.00;
                break;
            case 5:
                vlr = qtd * 1.50;
                break;
            default:
                System.out.println("Código Inválido");
        }

        // Saída
        System.out.printf("Total: R$ %.2f\n", + vlr);

        teclado.close();
    }
}
