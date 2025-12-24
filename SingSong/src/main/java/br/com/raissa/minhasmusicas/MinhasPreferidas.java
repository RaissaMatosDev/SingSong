package br.com.raissa.minhasmusicas;

public class MinhasPreferidas {


    public void inclui(Audio audio) {
        if (audio.getClassificacao() >= 9) {
            System.out.println(audio.getTitulo() + " é considerado sucesso absoluto e preferido por todos!");
        } else {
            System.out.println(audio.getTitulo() + " Tambem é um dos que todo mundo esta curtindo");
        }

    }
}
