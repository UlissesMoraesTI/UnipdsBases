//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String nome = "Sanduíche de Presunto do Chaves";
        String descricao = "Sanduíche de presunto simples, mas feito com muito amor";
        boolean emPromocao = true;
        double preco = 3.50;
        double precoComDesconto = 2.99;
        long id = 3_000_000_000L;
        int categoria = 2;

        double porcentagemDesconto = (preco - precoComDesconto ) / preco;

        System.out.println("% Desconto aplicado: " + porcentagemDesconto);

        if (emPromocao) {
            System.out.println("Preço Promocional DE: r$ " + preco + " POR: " + precoComDesconto);
        } else {
            System.out.println("Preço: " + preco);
        }

        /*
            Categorias
            ----------
            1 - Entradas
            2 - Pratos Principais
            3 - Sobremesas
            4 - Bebidas
         */

        System.out.println(" ");
        categoria = 2;

        if (categoria == 1) {
            System.out.println("1-Categoria_ifelse: Entradas");
        } else if (categoria == 2) {
            System.out.println("2-Categoria_ifelse: Pratos Principais");
        } else if (categoria == 3) {
            System.out.println("3-Categoria_ifelse: Sobremesas");
        } else if (categoria == 4) {
            System.out.println("4-Categoria_ifelse: Bebidas");
        } else {
            System.out.println("X-Categoria_ifelse: Não Cadastrada");
        }

        switch (categoria) {
            case 1:
            System.out.println("1-Categoria_switch: Entradas");
            break;
            case 2:
            System.out.println("2-Categoria_switch: Pratos Principais");
            break;
            case 3:
            System.out.println("3-Categoria_switch: Sobremesas");
            break;
            case 4:
            System.out.println("4-Categoria_switch: Bebidas");
            break;
            default:
            System.out.println("X-Categoria_switch: Não Cadastrada");
        }

        System.out.println("--------- ");
        System.out.println("          ");
    }
}