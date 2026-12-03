package sonora;

import java.util.ArrayList;

public class Playlist {
    private final String nome;
    private final Usuario dono;
    private final ArrayList<Conteudo> conteudos;

    public Playlist(String nome, Usuario dono) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome da playlist não pode ser vazio.");
        if (dono == null) throw new IllegalArgumentException("Dono da playlist não pode ser nulo.");
        this.nome = nome;
        this.dono = dono;
        this.conteudos = new ArrayList<>();
    }
    public String getNome() { return nome; }
    public Usuario getDono() { return dono; }
    public int getQuantidade() { return conteudos.size(); }
    public boolean adicionar(Conteudo conteudo) {
        if (conteudo == null) throw new IllegalArgumentException("O conteúdo não pode ser nulo.");
        return conteudos.add(conteudo);
    }
    public Conteudo getNaPosicao(int indice) { return conteudos.get(indice); }
    public boolean removerNaPosicao(int indice) { conteudos.remove(indice); return true; }
    public int getDuracaoTotalSegundos() {
        int total = 0;
        for (Conteudo conteudo : conteudos) total += conteudo.getDuracaoSegundos();
        return total;
    }
    public void reproduzirTudo() {
        for (Conteudo conteudo : conteudos) conteudo.reproduzir();
    }
}
