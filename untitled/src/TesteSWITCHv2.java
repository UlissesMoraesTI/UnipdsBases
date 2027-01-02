import java.util.Scanner;

public class TesteSWITCHv2 {
    public static void main(String[] args) {

        //entrada
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite o status do pedido: ");
        String status = teclado.nextLine();

        //processamento
        switch (status) {
            case "n":
            case "N":
                System.out.println("Negado");
                break;
            case "a":
            case "A":
                System.out.println("Aprovado");
                break;
            default:
                System.out.println("Status Inválido");
        }

        // Saída
        System.out.printf("Fim do Programa.");

        teclado.close();
    }
}
