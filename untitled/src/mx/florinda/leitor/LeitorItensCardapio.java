package mx.florinda.leitor;

import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;

public abstract interface LeitorItensCardapio {

    ItemCardapio[] processaArquivo() throws IOException;

    static LeitorItensCardapio criaLeitor(String nomeArquivo) throws Exception {

        LeitorItensCardapio leitor;

        if (nomeArquivo.endsWith(".csv")) {
            leitor = new LeitorItensCardapioCSV(nomeArquivo);
        } else if (nomeArquivo.endsWith(".json")) {
            leitor = new LeitorItensCardapioGSON(nomeArquivo);
        } else {
            throw new Exception("Extensão do arquivo é inválida: " + nomeArquivo);
        }
        return leitor;
    }
}
