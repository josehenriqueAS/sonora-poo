# Sonora: plataforma de streaming em Java (POO)

Sistema de linha de comando que simula uma plataforma de streaming de áudio com músicas, podcasts, playlists, planos de assinatura e anúncios. Foi construído em etapas, ao longo das listas de exercícios de Programação Orientada a Objetos (FURB, 2º semestre). Esta é a versão final.

## Conceitos de POO aplicados

- **Herança e classes abstratas:** `Conteudo` → `Musica` / `Podcast`; `Plano` → `PlanoGratuito` / `PlanoPago` → `PlanoIndividual` / `PlanoFamilia`
- **Interfaces:** `Reproduzivel` (que estende `Cronometravel`) e `Faturavel`
- **Polimorfismo:** o acervo e as playlists guardam `Conteudo` e misturam músicas e podcasts; a receita mensal soma tudo que é `Faturavel` (planos e anúncios) num único laço
- **Encapsulamento e validação** com tratamento de exceções na entrada do usuário

O diagrama de classes completo (Mermaid) está em [`docs/DIAGRAMA_CLASSES.md`](docs/DIAGRAMA_CLASSES.md).

## Funcionalidades

Cadastro de músicas, podcasts, usuários e anúncios; criação de playlists; busca e reprodução por ID; troca de plano; reprodução de playlist com anúncios para usuários do plano gratuito; listagem de episódios por apresentador; cálculo da receita mensal da plataforma.

## Como executar

Requer JDK 17 ou superior. Na raiz do projeto:

```bash
javac -d out src/sonora/*.java
java -cp out sonora.App
```

## Tecnologias

Java 17
