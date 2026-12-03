package sonora;

import java.util.ArrayList;

public class Plataforma {
    private final ArrayList<Conteudo> acervo = new ArrayList<>();
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final ArrayList<Anuncio> anuncios = new ArrayList<>();

    public boolean cadastrarMusica(Musica musica) { return cadastrarConteudo(musica); }
    public boolean cadastrarPodcast(Podcast podcast) { return cadastrarConteudo(podcast); }
    public boolean cadastrarConteudo(Conteudo conteudo) {
        if (conteudo == null) throw new IllegalArgumentException("Conteúdo não pode ser nulo.");
        return acervo.add(conteudo);
    }
    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuario == null) throw new IllegalArgumentException("Usuário não pode ser nulo.");
        return usuarios.add(usuario);
    }
    public boolean cadastrarAnuncio(Anuncio anuncio) {
        if (anuncio == null) throw new IllegalArgumentException("Anúncio não pode ser nulo.");
        return anuncios.add(anuncio);
    }
    public ArrayList<Anuncio> getAnuncios() { return new ArrayList<>(anuncios); }
    public ArrayList<Conteudo> getAcervo() { return new ArrayList<>(acervo); }
    public ArrayList<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }

    public Musica buscarMusicaPorId(int id) {
        for (Conteudo conteudo : acervo) if (conteudo.getId() == id && conteudo instanceof Musica) return (Musica) conteudo;
        return null;
    }
    public Musica buscarMusica(String titulo) {
        if (titulo == null) return null;
        for (Conteudo conteudo : acervo) if (conteudo instanceof Musica && conteudo.getTitulo().equalsIgnoreCase(titulo)) return (Musica) conteudo;
        return null;
    }
    public Conteudo buscarConteudoPorId(int id) {
        for (Conteudo conteudo : acervo) if (conteudo.getId() == id) return conteudo;
        return null;
    }
    public Usuario buscarUsuarioPorId(int id) {
        for (Usuario usuario : usuarios) if (usuario.getId() == id) return usuario;
        return null;
    }
    public int getTotalMusicas() { int n=0; for (Conteudo c:acervo) if(c instanceof Musica)n++; return n; }
    public int getTotalConteudos() { return acervo.size(); }
    public int getTotalUsuarios() { return usuarios.size(); }

    public double calcularReceitaMensal() {
        ArrayList<Faturavel> cobrancas = new ArrayList<>();
        for (Usuario usuario : usuarios) cobrancas.add(usuario.getPlano());
        cobrancas.addAll(anuncios);
        double total = 0;
        for (Faturavel cobranca : cobrancas) total += cobranca.calcularMensalidade();
        return total;
    }

    public void listarEpisodiosDe(String apresentador) {
        if (apresentador == null || apresentador.trim().isEmpty()) throw new IllegalArgumentException("Apresentador não pode ser vazio.");
        boolean encontrou = false;
        for (Conteudo conteudo : acervo) {
            if (conteudo instanceof Podcast) {
                Podcast podcast = (Podcast) conteudo;
                if (podcast.getApresentador().equalsIgnoreCase(apresentador)) {
                    System.out.println(podcast);
                    encontrou = true;
                }
            }
        }
        if (!encontrou) System.out.println("Nenhum episódio encontrado para esse apresentador.");
    }

    public void tocarPlaylist(Usuario ouvinte, Playlist playlist) {
        if (ouvinte == null || playlist == null) throw new IllegalArgumentException("O ouvinte e a playlist são obrigatórios.");
        ArrayList<Reproduzivel> fila = new ArrayList<>();
        int indiceAnuncio = 0;
        boolean inserirAnuncios = ouvinte.getPlano().temAnuncios() && !anuncios.isEmpty();
        for (int i = 0; i < playlist.getQuantidade(); i++) {
            fila.add(playlist.getNaPosicao(i));
            if (inserirAnuncios && (i + 1) % 2 == 0) {
                fila.add(anuncios.get(indiceAnuncio));
                indiceAnuncio = (indiceAnuncio + 1) % anuncios.size();
            }
        }
        for (Reproduzivel item : fila) {
            System.out.println("Duração: " + item.getDuracaoFormatada());
            item.reproduzir();
        }
    }
}
