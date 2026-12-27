package mx.florinda.leitor;

import mx.florinda.modelo.ItemCardapio;

import java.io.IOException;

public abstract interface LeitorItensCardapio {

    public ItemCardapio[] processaArquivo(String nomeArquivo) throws IOException;
}
