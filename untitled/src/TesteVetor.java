import java.util.Scanner;

public class TesteVetor {
    public static void main(String[] args) {

        double notas[] = new double[5];

        Scanner teclado = new Scanner(System.in);

        for (int i = 0; i < notas.length; i++) {

            System.out.println("Informe a nota[" + i + "] ");
            notas[i] = teclado.nextDouble();
        }

        int ind = 0;
        for (double nota : notas) {
            ind++;
            System.out.println("Nota[" + ind + "] nota = [" + nota + "]");
        }
    }
}
