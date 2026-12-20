public class Main {
       public static void main(String[] args) {

                ItemCardapio item1 = new ItemCardapio(1L, "Refresco do Chaves", "Suco de Limão que parece de tamarindo e tem gosto de groselha.", 2.99, 4);
                ItemCardapio item2 = new ItemCardapio(2L, "Sanduíche de Presunto do Chaves", "Sanduíche de presunto simples, mas feito com muito amor.", 3.50, 2);
                item2.definePromocao(2.99);
                ItemCardapio item3 = new ItemCardapio(3L, "Torta de Frango da Dona Florinda", "Torta de Frango com recheio cremoso e massa crocante.", 12.99, 2);
                item3.definePromocao(10.99);
                ItemCardapio item4 = new ItemCardapio(4L, "Pipoca do Quico", "Balde de pipoca preparado com carinho pelo Quico.", 4.99, 2);
                item4.definePromocao(3.99);
                ItemCardapio item5 = new ItemCardapio(5L, "Água de Jamaica", "Água aromatizada com hibisco e toque de açúcar.", 2.50, 4);
                item5.definePromocao(2.00);
                ItemCardapio item6 = new ItemCardapio(6L, "Churros do Chaves", "Churros recheados com doce de leite, clássicos e irresistíveis.", 4.99, 3);
                item6.definePromocao(3.99);
                ItemCardapio item7 = new ItemCardapio(7L, "Tacos de Carnitas", "Tacos recheados com carne tenra", 25.90, 2);

                ItemCardapio[] cardapio = {
                        item1,
                        item2,
                        item3,
                        item4,
                        item5,
                        item6,
                        item7
                };

                String linha = IO.readln();
                IO.println(linha);



                System.out.println(" ");
                System.out.println("Florinda Eats");
                System.out.println("O sabor da Vila direto pra você");
                System.out.println(" ");
                System.out.println(" ");

                System.out.println("Cardápio");
                System.out.println(" ");

                System.out.println(item1.obtemNomeCategoria());
                System.out.println(item1.nome);
                System.out.println(item1.descricao);

                if (item1.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item1.precoComDesconto) + " " + String.format("%.2f", item1.preco));
                } else {
                    System.out.println(String.format("%.2f",item1.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item2.obtemNomeCategoria());
                System.out.println(item2.nome);
                System.out.println(item2.descricao);

                if (item2.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item2.precoComDesconto) + " " + String.format("%.2f", item2.preco));
                } else {
                    System.out.println(String.format("%.2f",item2.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item3.obtemNomeCategoria());
                System.out.println(item3.nome);
                System.out.println(item3.descricao);
                if (item3.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item3.precoComDesconto) + " " + String.format("%.2f", item3.preco));
                } else {
                    System.out.println(String.format("%.2f",item3.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item4.obtemNomeCategoria());
                System.out.println(item4.nome);
                System.out.println(item4.descricao);

                if (item4.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item4.precoComDesconto) + " " + String.format("%.2f", item4.preco));
                } else {
                    System.out.println(String.format("%.2f",item4.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item5.obtemNomeCategoria());
                System.out.println(item5.nome);
                System.out.println(item5.descricao);
                if (item5.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item5.precoComDesconto) + " " + String.format("%.2f", item5.preco));
                } else {
                    System.out.println(String.format("%.2f",item5.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item6.obtemNomeCategoria());
                System.out.println(item6.nome);
                System.out.println(item6.descricao);
                if (item6.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item6.precoComDesconto) + " " + String.format("%.2f", item6.preco));
                } else {
                    System.out.println(String.format("%.2f",item6.preco));
                }

                System.out.println("-------------------------");

                System.out.println(item7.obtemNomeCategoria());
                System.out.println(item7.nome);
                System.out.println(item7.descricao);
                if (item7.emPromocao) {
                    System.out.println("Em promoção " + String.format("%.2f",item7.precoComDesconto) + " " + String.format("%.2f", item7.preco));
                } else {
                    System.out.println(String.format("%.2f",item7.preco));
                }

        /*System.out.println("Nome.....: " + item1.nome);
        System.out.println("Preco....: " + item1.preco);
        System.out.println("Id.......: " + item1.id);
        System.out.println("Categoria: " + item1.categoria);

        System.out.println("--Acima Objeto Vazio Default--");*/

        /*item1.nome = "Refresco do Chaves";
        item1.descricao = "Suco de Limão";
        item1.emPromocao = false;
        item1.preco = 4.50;
        item1.precoComDesconto = 4.50;
        item1.id = 1L;
        item1.categoria = 1;*/

        /*ItemCardapio item2 = new ItemCardapio();
        item2.nome = "Sanduíche de Presunto do Chaves";
        item2.descricao = "Sanduíche de presunto simples, mas feito com muito amor";
        item2.emPromocao = true;
        item2.preco = 3.50;
        item2.precoComDesconto = 2.99;
        item2.id = 2L;
        item2.categoria = 2;*/

                //double porcentagemDesconto = item2.calculaPorcentagemDesconto();

                //System.out.println("% Desconto aplicado: " + porcentagemDesconto);

        /*if (item2.emPromocao) {
            System.out.println("Preço Promocional DE: r$ " + item2.preco + " POR: " + item2.precoComDesconto);
        } else {
            System.out.println("Preço: " + item2.preco);
        }*/

        /*
            Categorias
            ----------
            1 - Entradas
            2 - Pratos Principais
            3 - Sobremesas
            4 - Bebidas
         */

        /*System.out.println(" ");
        item2.categoria = 2;

        if (item2.categoria == 1) {
            System.out.println("1-Categoria_ifelse: Entradas");
        } else if (item2.categoria == 2) {
            System.out.println("2-Categoria_ifelse: Pratos Principais");
        } else if (item2.categoria == 3) {
            System.out.println("3-Categoria_ifelse: Sobremesas");
        } else if (item2.categoria == 4) {
            System.out.println("4-Categoria_ifelse: Bebidas");
        } else {
            System.out.println("X-Categoria_ifelse: Não Cadastrada");
        }

        System.out.println("Categoria: " + item2.obtemNomeCategoria());*/

                //System.out.println("--------- ");
                //System.out.println("          ");

                //System.out.println("--Arrays--");
                //System.out.println("          ");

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

//classe

        class ItemCardapio {
            long id;
            String nome;
            String descricao;
            boolean emPromocao;
            double preco;
            double precoComDesconto;
            int categoria;

            //construtor
            ItemCardapio(long id, String nome, String descricao, double preco, int categoria) {
                this.id = id;
                this.nome = nome;
                this.descricao = descricao;
                this.preco = preco;
                this.categoria = categoria;
            }

            //metodos
            double calculaPorcentagemDesconto() {
                return (preco - precoComDesconto ) / preco;
            }

            String obtemNomeCategoria() {

                String descricaoCategoria = "";

                switch (categoria) {
                    case 1:
                        descricaoCategoria = "Entradas";
                        break;
                    case 2:
                        descricaoCategoria = "Pratos Principais";
                        break;
                    case 3:
                        descricaoCategoria = "Sobremesas";
                        break;
                    case 4:
                        descricaoCategoria = "Bebidas";
                        break;
                    default:
                        descricaoCategoria = "Não Cadastrado";
                }
                return descricaoCategoria;
            }

            void definePromocao(double precoComDesconto) {
                this.emPromocao = true;
                this.precoComDesconto = precoComDesconto;
            }
        }
