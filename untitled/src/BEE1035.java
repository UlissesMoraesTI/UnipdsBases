import java.util.Scanner;

public class BEE1035 {
    public static void main(String[] args) {

        //entrada
        Scanner teclado = new Scanner(System.in);
        int A = teclado.nextInt();
        int B = teclado.nextInt();
        int C = teclado.nextInt();
        int D = teclado.nextInt();

        String status = "Valores nao aceitos";

        //processamento
        if ((B > C) && (D > A)) {
            int somaCD = (C + D);
            int somaAB = (A + B);
            if (somaCD > somaAB) {
                if ((C >= 0) && (D >= 0)) {
                    if (A % 2 == 0) {
                        status = "Valores aceitos";
                    }
                }
            }
        }

        // Saída
        System.out.println(status);

        teclado.close();
    }
}
