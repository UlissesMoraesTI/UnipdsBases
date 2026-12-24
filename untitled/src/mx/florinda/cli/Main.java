import mx.florinda.modelo.Cardapio;
import mx.florinda.modelo.ItemCardapio;

void main() throws IOException {

    String nomeArquivo = IO.readln("Digite o nome do arquivo: ");

    Cardapio cardapio = new Cardapio(nomeArquivo);

    String linha = IO.readln("Digite um id de um item de cardápio: ");
    long idSelecionado = Long.parseLong(linha);

    ItemCardapio itemSelecionado = cardapio.getItemPorId(idSelecionado);

    System.out.println(" ");
    System.out.println("Florinda Eats");
    System.out.println("O sabor da Vila direto pra você");
    System.out.println(" ");

    System.out.println("Cardápio");
    System.out.println(" ");

    IO.println("Dados do item de id: " + itemSelecionado.getId());
    IO.println(itemSelecionado.getNome());
    IO.println(itemSelecionado.getDescricao());

    if (itemSelecionado.isEmPromocao()) {
        IO.println("Em promoção " + String.format("%.2f",itemSelecionado.getPrecoComDesconto()) + " " + String.format("%.2f", itemSelecionado.getPreco()));
    } else {
        IO.println(String.format("%.2f",itemSelecionado.getPreco()));
    }

    IO.println("Preco..: " + itemSelecionado.getPreco());
    IO.println("Imposto: " + itemSelecionado.getImposto());

    System.out.println(" ");
    System.out.println("-----fim-----selecao-----");
    System.out.println(" ");

    System.out.println(" ");
    System.out.println("-----Arrays-------------");
    System.out.println(" ");

    double[] precos = new double[7];

    precos[0] =  2.99;
    precos[1] =  3.50;
    precos[2] = 12.99;
    precos[3] =  4.99;
    precos[4] =  2.50;
    precos[5] =  4.99;
    precos[6] = 25.90;

    boolean[] emPromocao = { false, true, true, true, true, true, false };

    IO.println("Soma dos preços...........: " + cardapio.getSomaDosPrecos());
    IO.println("Total de itens em promoção: " + cardapio.getTotalDeItensEmPromocao());

    double precoLimite = 10.0;
    IO.println("O primeiro preço que é maior que " + precoLimite + " : " + cardapio.getPrimeiroPrecoMaiorQueLimite(precoLimite));

    System.out.println(" ");
    System.out.println("---Imprimir todos os precos menores ou iguais ao limite---");
    System.out.println(" ");

    for (ItemCardapio item : cardapio.getItens()) {
        if (item.getPreco() <= precoLimite) {
            IO.println("Preço menor que " + precoLimite + " : " + item.getPreco());
        }
    }
/*
    TODO: Achar o 1º. preço maior que 10.00
*/
    double precoParametro = 10.00;

    for (double preco : precos) {
        if (preco > precoParametro) {
            System.out.println(preco);
            break;
        }
    }

        /*
         TODO: Achar o 1º. preço maior que 10.00
        */
    precoParametro = 10.00;

    for (double preco : precos) {
        if (preco <= precoParametro) {
            System.out.println(preco);
            continue;
        }
    }
}