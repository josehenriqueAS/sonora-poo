# Diagrama de classes — Sonora (L10 / Unidade 5)

```mermaid
classDiagram
    class Cronometravel {<<interface>>
+getDuracaoSegundos() int
+getDuracaoFormatada() String}
    class Reproduzivel {<<interface>>
+reproduzir() void}
    class Faturavel {<<interface>>
+calcularMensalidade() double}
    Reproduzivel --|> Cronometravel
    class Conteudo {<<abstract>>
-id int
-titulo String
-duracaoSegundos int
-reproducoes int
+getCreditos() String
+reproduzir() final void}
    Conteudo ..|> Reproduzivel
    class Musica { -artista String
-album String
+getCreditos() String }
    class Podcast { -apresentador String
-numeroEpisodio int
+getCreditos() String }
    Conteudo <|-- Musica
    Conteudo <|-- Podcast
    class Anuncio { -anunciante String
-titulo String
-duracaoSegundos int
-valorPorMilImpressoes double
-impressoes int
+reproduzir() void
+calcularValorVeiculacao() double
+calcularMensalidade() double }
    Anuncio ..|> Faturavel
    Anuncio ..|> Reproduzivel
    class Plano {<<abstract>>
-nome String
-maxDispositivos int
+temAnuncios() boolean
+resumo() final String}
    Plano ..|> Faturavel
    class PlanoPago {<<abstract>>
-precoMensal double}
    class PlanoGratuito {<<final>>}
    class PlanoIndividual
    class PlanoFamilia { -quantidadeMembros int }
    Plano <|-- PlanoPago
    Plano <|-- PlanoGratuito
    PlanoPago <|-- PlanoIndividual
    PlanoPago <|-- PlanoFamilia
    class Usuario { -id int
-nome String
-email String
-plano Plano }
    Usuario --> Plano : possui 1
    class Playlist { -nome String
-conteudos ArrayList~Conteudo~ }
    Playlist --> Usuario : dono 1
    Playlist o-- "0..*" Conteudo : contém
    class Plataforma { -acervo ArrayList~Conteudo~
-usuarios ArrayList~Usuario~
-anuncios ArrayList~Anuncio~
+calcularReceitaMensal() double
+listarEpisodiosDe(String) void
+tocarPlaylist(Usuario, Playlist) void }
    Plataforma o-- "0..*" Conteudo : acervo
    Plataforma o-- "0..*" Usuario : usuários
    Plataforma o-- "0..*" Anuncio : anúncios
```

## Relações e decisões principais
- `Playlist` guarda `ArrayList<Conteudo>` e pode misturar músicas e podcasts.
- `Plataforma` mantém um acervo polimórfico de `Conteudo` e uma coleção separada de anúncios.
- `Conteudo` implementa `Reproduzivel`; `Reproduzivel` herda de `Cronometravel`.
- `Plano` e `Anuncio` implementam `Faturavel`, sem relação de herança entre si.
- `Anuncio` implementa simultaneamente `Faturavel` e `Reproduzivel`.
- A receita agrega `Faturavel` em uma coleção comum e soma com um único laço.
