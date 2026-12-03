package sonora;

import java.util.Scanner;

public class App {
    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma();
        Musica musica1 = new Musica("Bohemian Rhapsody", 355, "Queen", "A Night at the Opera");
        Musica musica2 = new Musica("Imagine", 183, "John Lennon", "Imagine");
        Podcast podcast = new Podcast("Tecnologia em foco", 1800, "Ana Silva", 1);
        plataforma.cadastrarMusica(musica1);
        plataforma.cadastrarMusica(musica2);
        plataforma.cadastrarPodcast(podcast);
        Usuario usuarioDemo = new Usuario("Usuário gratuito", "gratuito@sonora.com");
        plataforma.cadastrarUsuario(usuarioDemo);
        plataforma.cadastrarAnuncio(new Anuncio("Torrefação Serrana", "Café da Serra", 20, 35.0));

        demonstrarTipoEstatico();
        System.out.println("Sonora iniciado com músicas, podcast, usuário gratuito e anúncio de demonstração.");
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            try {
                switch (opcao) {
                    case 1 -> cadastrarMusica(plataforma);
                    case 2 -> cadastrarUsuario(plataforma);
                    case 3 -> criarPlaylist(plataforma);
                    case 4 -> buscarConteudo(plataforma);
                    case 5 -> reproduzirConteudo(plataforma);
                    case 6 -> listarAcervo(plataforma);
                    case 7 -> demonstrarSeguir(plataforma);
                    case 8 -> trocarPlano(plataforma);
                    case 9 -> mostrarPlano(plataforma);
                    case 10 -> cadastrarPodcast(plataforma);
                    case 11 -> cadastrarAnuncio(plataforma);
                    case 12 -> tocarPlaylist(plataforma);
                    case 13 -> listarEpisodios(plataforma);
                    case 14 -> System.out.printf("Receita mensal atual: R$ %.2f%n", plataforma.calcularReceitaMensal());
                    case 15 -> mostrarAnuncios(plataforma);
                    case 0 -> System.out.println("Programa encerrado.");
                    default -> System.out.println("Opção inválida. Escolha uma opção do menu.");
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Não foi possível concluir a operação: entrada inválida.");
            }
            if (opcao != 0) System.out.println("----------------------------------------");
        } while (opcao != 0);
        teclado.close();
    }

    private static void exibirMenu() {
        System.out.println("\n========== SONORA ==========");
        System.out.println("1 - Cadastrar música");
        System.out.println("2 - Cadastrar usuário");
        System.out.println("3 - Criar playlist e adicionar conteúdos");
        System.out.println("4 - Buscar conteúdo por ID");
        System.out.println("5 - Reproduzir conteúdo por ID");
        System.out.println("6 - Listar acervo");
        System.out.println("7 - Testar seguir usuário");
        System.out.println("8 - Trocar plano do usuário");
        System.out.println("9 - Exibir plano atual");
        System.out.println("10 - Cadastrar podcast");
        System.out.println("11 - Cadastrar anúncio");
        System.out.println("12 - Tocar playlist para um usuário");
        System.out.println("13 - Listar episódios por apresentador");
        System.out.println("14 - Exibir receita mensal");
        System.out.println("15 - Exibir anúncios e impressões");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try { return Integer.parseInt(teclado.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Digite um número inteiro válido."); }
        }
    }
    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try { return Double.parseDouble(teclado.nextLine().trim().replace(',', '.')); }
            catch (NumberFormatException e) { System.out.println("Digite um valor numérico válido."); }
        }
    }
    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine().trim();
    }

    private static void demonstrarTipoEstatico() {
        System.out.println("=== TIPO ESTÁTICO E DINÂMICO ===");
        Conteudo c = new Podcast("Podcast demonstrativo", 60, "Apresentador exemplo", 1);
        // Tipo estático: Conteudo. Tipo dinâmico: Podcast.
        System.out.println("Tipo estático da variável c: Conteudo; tipo dinâmico do objeto: Podcast.");
        // c.getApresentador(); // Não compila: getApresentador() não existe no tipo estático Conteudo.
        System.out.println("A chamada c.getApresentador() está comentada porque esse método não pertence a Conteudo.");
    }

    private static void cadastrarMusica(Plataforma p) {
        String titulo=lerTexto("Título: "), artista=lerTexto("Artista: ");
        int duracao=lerInteiro("Duração em segundos: ");
        String album=lerTexto("Álbum: ");
        Musica m=new Musica(titulo,duracao,artista,album); p.cadastrarMusica(m);
        System.out.println("Música cadastrada com ID " + m.getId());
    }
    private static void cadastrarPodcast(Plataforma p) {
        String titulo=lerTexto("Título do podcast/episódio: ");
        int duracao=lerInteiro("Duração em segundos: ");
        String apresentador=lerTexto("Apresentador: ");
        int episodio=lerInteiro("Número do episódio: ");
        Podcast podcast=new Podcast(titulo,duracao,apresentador,episodio); p.cadastrarPodcast(podcast);
        System.out.println("Podcast cadastrado com ID " + podcast.getId());
    }
    private static void cadastrarUsuario(Plataforma p) {
        Usuario u=new Usuario(lerTexto("Nome: "),lerTexto("E-mail: ")); p.cadastrarUsuario(u);
        System.out.println("Usuário cadastrado. ID: " + u.getId() + " | Plano inicial: " + u.getPlano().resumo());
    }
    private static void cadastrarAnuncio(Plataforma p) {
        String anunciante=lerTexto("Anunciante: "), titulo=lerTexto("Título do anúncio: ");
        int duracao=lerInteiro("Duração em segundos: ");
        double valor=lerDouble("Valor por mil impressões (R$): ");
        p.cadastrarAnuncio(new Anuncio(anunciante,titulo,duracao,valor));
        System.out.println("Anúncio cadastrado.");
    }
    private static void criarPlaylist(Plataforma p) {
        int idUsuario=lerInteiro("ID do dono da playlist: "); Usuario dono=p.buscarUsuarioPorId(idUsuario);
        if(dono==null){System.out.println("Usuário não encontrado.");return;}
        Playlist playlist=new Playlist(lerTexto("Nome da playlist: "),dono);
        System.out.println("Informe os IDs dos conteúdos a adicionar; 0 encerra.");
        while(true){
            int id=lerInteiro("ID do conteúdo (0 para terminar): "); if(id==0)break;
            Conteudo c=p.buscarConteudoPorId(id);
            if(c==null)System.out.println("Conteúdo não encontrado."); else {playlist.adicionar(c);System.out.println("Adicionado: "+c.getTitulo());}
        }
        System.out.println("Playlist '"+playlist.getNome()+"' criada com "+playlist.getQuantidade()+" item(ns), duração total "+new Cronometravel(){public int getDuracaoSegundos(){return playlist.getDuracaoTotalSegundos();}}.getDuracaoFormatada()+".");
        if(playlist.getQuantidade()>0){
            String tocar=lerTexto("Deseja tocar agora? (s/n): ");
            if(tocar.equalsIgnoreCase("s"))p.tocarPlaylist(dono,playlist);
        }
    }
    private static void buscarConteudo(Plataforma p) {
        int id=lerInteiro("ID do conteúdo: "); Conteudo c=p.buscarConteudoPorId(id);
        if(c==null)System.out.println("Conteúdo não encontrado."); else System.out.println(c+" | duração "+c.getDuracaoFormatada()+" | reproduções: "+c.getReproducoes());
    }
    private static void reproduzirConteudo(Plataforma p) {
        int id=lerInteiro("ID do conteúdo: "); Conteudo c=p.buscarConteudoPorId(id);
        if(c==null){System.out.println("Conteúdo não encontrado.");return;} c.reproduzir();
    }
    private static void listarAcervo(Plataforma p) {
        System.out.println("=== ACERVO ===");
        if(p.getAcervo().isEmpty())System.out.println("Acervo vazio.");
        for(Conteudo c:p.getAcervo())System.out.println(c+" | "+c.getDuracaoFormatada()+" | reproduções: "+c.getReproducoes());
    }
    private static void demonstrarSeguir(Plataforma p) {
        Usuario a=p.buscarUsuarioPorId(lerInteiro("ID de quem vai seguir: "));
        Usuario b=p.buscarUsuarioPorId(lerInteiro("ID de quem será seguido: "));
        if(a==null||b==null){System.out.println("Um dos usuários não foi encontrado.");return;}
        a.seguir(b);System.out.println(a.getNome()+" agora segue "+a.getQuantidadeSeguindo()+" usuário(s).");
        a.deixarDeSeguir(b);System.out.println("Após deixar de seguir: "+a.getQuantidadeSeguindo()+" usuário(s).");
    }
    private static void trocarPlano(Plataforma p) {
        Usuario u=p.buscarUsuarioPorId(lerInteiro("ID do usuário: ")); if(u==null){System.out.println("Usuário não encontrado.");return;}
        System.out.println("1-Gratuito  2-Individual  3-Família"); int tipo=lerInteiro("Plano: ");
        switch(tipo){case 1->u.assinar(new PlanoGratuito());case 2->u.assinar(new PlanoIndividual(lerDouble("Preço mensal: ")));case 3->u.assinar(new PlanoFamilia(lerDouble("Preço base mensal: "),lerInteiro("Quantidade de membros (1 a 6): ")));default->{System.out.println("Plano inválido.");return;}}
        System.out.println("Plano atualizado: "+u.getPlano().resumo());
    }
    private static void mostrarPlano(Plataforma p) {
        Usuario u=p.buscarUsuarioPorId(lerInteiro("ID do usuário: ")); if(u==null){System.out.println("Usuário não encontrado.");return;}
        System.out.println(u.getNome()+" | "+u.getPlano().resumo()+" | Tem anúncios: "+(u.getPlano().temAnuncios()?"Sim":"Não"));
    }
    private static void tocarPlaylist(Plataforma p) {
        Usuario u=p.buscarUsuarioPorId(lerInteiro("ID do usuário ouvinte: ")); if(u==null){System.out.println("Usuário não encontrado.");return;}
        String nome=lerTexto("Nome da playlist: "); Usuario dono=u;
        Playlist pl=new Playlist(nome,dono);
        System.out.println("Adicione IDs de conteúdos; 0 encerra.");
        while(true){int id=lerInteiro("ID: ");if(id==0)break;Conteudo c=p.buscarConteudoPorId(id);if(c==null)System.out.println("Conteúdo não encontrado.");else pl.adicionar(c);}
        if(pl.getQuantidade()==0){System.out.println("Playlist vazia; nada para tocar.");return;}
        double antes=p.calcularReceitaMensal();
        System.out.printf("Receita antes da reprodução: R$ %.4f%n",antes);
        p.tocarPlaylist(u,pl);
        System.out.printf("Receita depois da reprodução: R$ %.4f%n",p.calcularReceitaMensal());
    }
    private static void listarEpisodios(Plataforma p) { p.listarEpisodiosDe(lerTexto("Nome do apresentador: ")); }
    private static void mostrarAnuncios(Plataforma p) {
        if(p.getAnuncios().isEmpty())System.out.println("Nenhum anúncio cadastrado.");
        for(Anuncio a:p.getAnuncios())System.out.printf("%s | R$ %.4f faturados%n",a,a.calcularValorVeiculacao());
    }
}
