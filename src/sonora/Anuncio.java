package sonora;

public class Anuncio implements Faturavel, Reproduzivel {
    private final String anunciante;
    private final String titulo;
    private final int duracaoSegundos;
    private final double valorPorMilImpressoes;
    private int impressoes;

    public Anuncio(String anunciante, String titulo, int duracaoSegundos, double valorPorMilImpressoes) {
        if (anunciante == null || anunciante.trim().isEmpty())
            throw new IllegalArgumentException("Anunciante não pode ser vazio.");
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("Título do anúncio não pode ser vazio.");
        if (duracaoSegundos <= 0)
            throw new IllegalArgumentException("Duração do anúncio deve ser maior que zero.");
        if (valorPorMilImpressoes <= 0)
            throw new IllegalArgumentException("Valor por mil impressões deve ser maior que zero.");
        this.anunciante = anunciante;
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
        this.valorPorMilImpressoes = valorPorMilImpressoes;
        this.impressoes = 0;
    }

    public String getAnunciante() { return anunciante; }
    public String getTitulo() { return titulo; }
    @Override public int getDuracaoSegundos() { return duracaoSegundos; }
    public double getValorPorMilImpressoes() { return valorPorMilImpressoes; }
    public int getImpressoes() { return impressoes; }

    @Override
    public void reproduzir() {
        impressoes++;
        System.out.println("[Anuncio] " + titulo + " - oferecimento de " + anunciante + ".");
    }

    public double calcularValorVeiculacao() {
        return impressoes / 1000.0 * valorPorMilImpressoes;
    }

    @Override
    public double calcularMensalidade() { return calcularValorVeiculacao(); }

    @Override
    public String toString() {
        return "Anúncio: " + titulo + " | Anunciante: " + anunciante + " | "
                + getDuracaoFormatada() + " | Impressões: " + impressoes;
    }
}
