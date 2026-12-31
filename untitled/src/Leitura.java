import java.util.Scanner;

public class Leitura {
    static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int a;
        float b;
        double c;

        /*
        System.out.println("Digite número inteiro: ");
        a = teclado.nextInt();

        System.out.println("Digite número float: ");
        b = teclado.nextFloat();

        System.out.println("Digite número double: ");
        c = teclado.nextDouble();

        System.out.println("Inteiro: " + a);
        System.out.println("Float..: " + b);
        System.out.println("Double.: " + c);
        */

        String nome;
        int codigo;
        double salario;

        System.out.println("Digite seu código: ");
        codigo = Integer.parseInt(teclado.nextLine());

        System.out.println("Digite seu nome: ");
        nome = teclado.nextLine();

        System.out.println("Digite seu salario: ");
        salario = Double.parseDouble(teclado.nextLine());

        System.out.println("Código.: " + codigo);
        System.out.println("Nome...: " + nome);
        System.out.println("Salário: " + salario);

        teclado.close();
    }
}
