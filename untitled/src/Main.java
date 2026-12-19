//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String nomeItem1 = "Refresco do Chaves";
        String descricaoItem1 = "Suco de Limão";
        boolean emPromocaoItem1 = false;
        double precoItem1 = 4.50;
        double precoComDescontoItem1 = 4.50;
        long idItem1 = 1L;
        int categoriaItem1 = 1;


        String nomeItem2 = "Sanduíche de Presunto do Chaves";
        String descricaoItem2 = "Sanduíche de presunto simples, mas feito com muito amor";
        boolean emPromocaoItem2 = true;
        double precoItem2 = 3.50;
        double precoComDescontoItem2 = 2.99;
        long idItem2 = 2L;
        int categoriaItem2 = 2;

        double porcentagemDesconto = (precoItem2 - precoComDescontoItem2 ) / precoItem2;

        System.out.println("% Desconto aplicado: " + porcentagemDesconto);

        if (emPromocaoItem2) {
            System.out.println("Preço Promocional DE: r$ " + precoItem2 + " POR: " + precoComDescontoItem2);
        } else {
            System.out.println("Preço: " + precoItem2);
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
        categoriaItem2 = 2;

        if (categoriaItem2 == 1) {
            System.out.println("1-Categoria_ifelse: Entradas");
        } else if (categoriaItem2 == 2) {
            System.out.println("2-Categoria_ifelse: Pratos Principais");
        } else if (categoriaItem2 == 3) {
            System.out.println("3-Categoria_ifelse: Sobremesas");
        } else if (categoriaItem2 == 4) {
            System.out.println("4-Categoria_ifelse: Bebidas");
        } else {
            System.out.println("X-Categoria_ifelse: Não Cadastrada");
        }

        switch (categoriaItem2) {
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

        System.out.println("--Arrays--");
        System.out.println("          ");

        double[] precos = new double[7];

        precos[0] =  2.99;
        precos[1] =  3.50;
        precos[2] = 12.99;
        precos[3] =  4.99;
        precos[4] =  2.50;
        precos[5] =  4.99;
        precos[6] = 25.90;

        boolean[] emPromocao = { false, true, true, true, true, true, false };

        System.out.println("Preço do Item 3 : " + precos[2]);
        System.out.println("Tamanho do array: " + precos.length);

        System.out.println("O segundo item tem produção? " + emPromocao[1]);

        /*
           WHILE
        */
        double totalDePrecos = 0.0;
        int contador = 0;

        while (contador < precos.length) {

            totalDePrecos += precos[contador];

            contador++;
        }

        System.out.println("Total dos Preços_While....: " + totalDePrecos);

         /*
           DO WHILE
         */
        totalDePrecos = 0.0;
        contador = 0;

        do {

            totalDePrecos += precos[contador];

            contador++;

        } while ( contador < precos.length );

        System.out.println("Total dos Preços_DoWhile..: " + totalDePrecos);

        /*
           FOR
        */
        totalDePrecos = 0.0;
        contador = 0;

        for (contador = 0; contador < precos.length; contador++) {

            totalDePrecos += precos[contador];
        }

        System.out.println("Total dos Preços_FOR......: " + totalDePrecos);

        /*
           WHILE
        */
        totalDePrecos = 0.0;
        contador = precos.length - 1;

        while (contador >= 0) {
            //System.out.println(contador);
            //System.out.println(precos[contador]);

            totalDePrecos += precos[contador];

            //System.out.println(totalDePrecos);

            contador--;
        }

        System.out.printf("Total dos Preços_While...I: %.2f%n", totalDePrecos);

        /*
           DO WHILE
        */
        totalDePrecos = 0.0;
        contador = precos.length - 1;

        do {
            //System.out.println(contador);
            //System.out.println(precos[contador]);

            totalDePrecos = totalDePrecos + precos[contador];

            //System.out.println(totalDePrecos);

            contador--;

        } while ( contador >= 0 );

        System.out.printf("Total dos Preços_DoWhile.I: %.2f%n", totalDePrecos);

        /*
           FOR
        */
        totalDePrecos = 0.0;

        for (contador = precos.length - 1; contador >= 0; contador--) {

            totalDePrecos += precos[contador];
        }

        System.out.printf("Total dos Preços_FOR.....I: %.2f%n", totalDePrecos);
    /*
        forEach
    */
    totalDePrecos = 0.0;
    contador = 0;

    for(double preco : precos) {
        totalDePrecos += preco;
    }

    System.out.printf("Total dos Preços_forEach.I: %.2f%n", totalDePrecos);

        int totalDeItensEmPromocao = 0;
        int j = emPromocao.length - 1;

        do {
            if(emPromocao[j] ) {
                totalDeItensEmPromocao++;
            }
            j--;
        } while (j >= 0);

        System.out.println("Total de Itens em Promoção: " + totalDeItensEmPromocao);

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
}