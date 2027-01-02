import java.util.Scanner;

public class TesteWhile {
    public static void main(String[] args) {

        //entrada
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe qual taboada deseja: ");
        int tabuada = teclado.nextInt();
        System.out.println("Informe qual calculo deseja: ");
        int calculo = teclado.nextInt();

        //processamento
        int contador = 1;
        while (contador <= calculo) {
            System.out.println("Taboada do " + tabuada + " x " + contador + " = " + contador * tabuada);
            contador++;
        }

        // Saída
        System.out.printf("Fim do Programa.");

        teclado.close();
    }
}
