import br.com.alura.screenmatch.calculos.CalculadoraTempo;
import br.com.alura.screenmatch.calculos.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.Episodio;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("Carros");
        meuFilme.setAnoLancamento(2006);
        meuFilme.setDuracaoMinutos(116);
        meuFilme.setIncluidoNoPlano(true);

        Filme outro = new Filme();
        outro.setNome("Toy Story 3");
        outro.setAnoLancamento(2010);
        outro.setDuracaoMinutos(103);
        outro.setIncluidoNoPlano(true);

        Filme favorito = new Filme();
        favorito.setNome("Corra!");
        favorito.setAnoLancamento(2017);
        favorito.setDuracaoMinutos(104);
        favorito.setIncluidoNoPlano(true);

        Serie serie = new Serie();
        serie.setNome("Attack on Titan");
        serie.setAnoLancamento(2013);
        serie.setIncluidoNoPlano(true);
        serie.setAtiva(true);
        serie.setTemporadas(4);
        serie.setEpisodiosPorTemporada(25);
        serie.setMinutosPorEpisodio(20);

        CalculadoraTempo calculadora = new CalculadoraTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outro);
        calculadora.inclui(serie);

        System.out.println("Tempo total: " + calculadora.getTempoTotal());

        meuFilme.exibeFicha();

        meuFilme.avalia(7);
        meuFilme.avalia(8);
        meuFilme.avalia(9);
        meuFilme.avalia(10);
        System.out.println("Total de avaliações: " + meuFilme.getTotalAvaliacoes());
        System.out.println(meuFilme.pegaMedia());
        //System.out.println(meuFilme.somaAvalicoes);
        //System.out.println(meuFilme.totalAvaliacoes);
        //System.out.println(meuFilme.pegaMedia());

        Episodio primeiro = new Episodio();
        primeiro.setNumero(1);
        primeiro.setSerie(serie);
        primeiro.setTotalVisualizacoes(200);

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtrar(meuFilme);
        filtro.filtrar(outro);
        filtro.filtrar(primeiro);

        ArrayList<Filme> listaDeFilmes = new ArrayList<>();
        listaDeFilmes.add(meuFilme);
        listaDeFilmes.add(outro);
        listaDeFilmes.add(favorito);

        System.out.println("Tamanho da Lista: " + listaDeFilmes.size());
        System.out.println("Primeiro " + listaDeFilmes.get(0));
        System.out.println(listaDeFilmes);
    }
}
