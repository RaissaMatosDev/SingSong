package br.com.raissa.principal;

import br.com.raissa.minhasmusicas.MinhasPreferidas;
import br.com.raissa.minhasmusicas.Musica;
import br.com.raissa.minhasmusicas.Podcast;

public class Main {
    public static void main(String[] args) {
        Musica minha = new Musica();
        Podcast meuPod = new Podcast();

        minha.setTitulo("Forever");
        minha.setArtista("KISS");


        for (int i = 0; i < 1000; i++) {
            minha.reproduzir();

        }
        for (int i = 0; i < 50; i++) {
            minha.curtir();
        }
        meuPod.setTitulo("Deus Conosco");
        meuPod.setHost("Maria Marcal");

        for (int i = 0; i < 10; i++) {
            meuPod.reproduzir();

        }
        for (int i = 0; i < 5; i++) {
            meuPod.curtir();
        }

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(meuPod);
        preferidas.inclui(minha);

    }
}
