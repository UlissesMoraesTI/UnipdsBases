package mx.florinda.leitor;

import mx.florinda.modelo.CategoriaCardapio;
import mx.florinda.modelo.ItemCardapio;
import mx.florinda.modelo.isento.ItemCardapioIsento;

public class LeitorItensCardapioJSOX extends LeitorItensCardapioBase {

    public LeitorItensCardapioJSOX(String nomeArquivo) {
        super(nomeArquivo);
    }

    @Override
    protected ItemCardapio processaLinha(String linha) {

        linha = linha.replace("[", "");
        linha = linha.replace("]", "");
        linha = linha.replace("{", "");
        linha = linha.replace("}", "");
        linha = linha.replace("\"", "");
        String[] partes = linha.split(",");

        String parteId = partes[0];
        String[] propriedadeEvalorId = parteId.split(":");
        String valorId = propriedadeEvalorId[1].trim();
        long id = Long.parseLong(valorId);

        String parteNome = partes[1];
        String[] propriedadeEvalorNome = parteNome.split(":");
        String nome = propriedadeEvalorNome[1].trim();

        String parteDescricao = partes[2];
        String[] propriedadeEvalorDescricao = parteDescricao.split(":");
        String descricao = propriedadeEvalorDescricao[1].trim();

        String partePreco = partes[3];
        String[] propriedadeEvalorPreco = partePreco.split(":");
        String valorPreco = propriedadeEvalorPreco[1].trim();
        double preco = Double.parseDouble(valorPreco);

        String parteCategoria = partes[4];
        String[] propriedadeEvalorCategoria = parteCategoria.split(":");
        String valorCategoria = propriedadeEvalorCategoria[1].trim();
        CategoriaCardapio categoria = CategoriaCardapio.valueOf(valorCategoria);

        ItemCardapio item;

        String parteImpostoIsento = partes[7];
        String[] propriedadeEvalorImpostoIsento = parteImpostoIsento.split(":");
        String valorImpostoIsento = propriedadeEvalorImpostoIsento[1].trim();
        boolean impostoIsento = Boolean.parseBoolean(valorImpostoIsento);
        if (impostoIsento) {
            item = new ItemCardapioIsento(id, nome, descricao, preco, categoria);
        } else {
            item = new ItemCardapio(id, nome, descricao, preco, categoria);
        }

        String parteEmPromocao = partes[5];
        String[] propriedadeEvalorEmPromocao = parteEmPromocao.split(":");
        String valorEmPromocao = propriedadeEvalorEmPromocao[1].trim();
        boolean emPromocao = Boolean.parseBoolean(valorEmPromocao);

        if (emPromocao) {
            String partePrecoDesconto = partes[6];
            String[] propriedadeEvalorPrecoDesconto = partePrecoDesconto.split(":");
            String valorPrecoDesconto = propriedadeEvalorPrecoDesconto[1].trim();
            double precoDesconto = Double.parseDouble(valorPrecoDesconto);
            item.setPromocao(precoDesconto);
        }
        return item;
    }
}
