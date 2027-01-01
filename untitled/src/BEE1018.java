import java.util.Scanner;

public class BEE1018 {
    public static void main(String[] args) {

        //entrada
        Scanner teclado = new Scanner(System.in);
        int valor;
        valor = teclado.nextInt();
        System.out.println(valor);

        //processamento
        int nota100 = valor / 100;
        int rest100 = valor % 100;
        // Saída
        System.out.println(nota100 + " nota(s) de R$ 100,00");

        int nota050 = rest100 / 50;
        int rest050 = rest100 % 50;
        // Saída
        System.out.println(nota050 + " nota(s) de R$ 50,00");

        int nota020 = rest050 / 20;
        int rest020 = rest050 % 20;
        // Saída
        System.out.println(nota020 + " nota(s) de R$ 20,00");

        int nota010 = rest020 / 10;
        int rest010 = rest020 % 10;
        // Saída
        System.out.println(nota010 + " nota(s) de R$ 10,00");

        int nota005 = rest010 / 5;
        int rest005 = rest010 % 5;
        // Saída
        System.out.println(nota005 + " nota(s) de R$ 5,00");

        int nota002 = rest005 / 2;
        int rest002 = rest005 % 2;
        // Saída
        System.out.println(nota002 + " nota(s) de R$ 2,00");

        int nota001 = rest002 / 1;
        int rest001 = rest002 % 1;
        // Saída
        System.out.println(nota001 + " nota(s) de R$ 1,00");

        teclado.close();
    }
}
