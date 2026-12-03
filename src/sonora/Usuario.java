package sonora;

import java.util.ArrayList;

public class Usuario {

    private static int proximoId = 1;

    private final int id;
    private final String nome;
    private final String email;
    private final ArrayList<Usuario> seguindo;
    private Plano plano;

    public Usuario(String nome, String email) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio.");
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido.");
        }

        this.id = proximoId++;
        this.nome = nome;
        this.email = email;
        this.seguindo = new ArrayList<>();
        this.plano = new PlanoGratuito();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Plano getPlano() {
        return plano;
    }

    public void assinar(Plano novoPlano) {
        if (novoPlano == null) {
            throw new IllegalArgumentException("Plano não pode ser nulo.");
        }
        this.plano = novoPlano;
    }

    public void seguir(Usuario outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo.");
        }
        if (outro == this) {
            throw new IllegalArgumentException("Um usuário não pode seguir a si mesmo.");
        }
        if (!seguindo.contains(outro)) {
            seguindo.add(outro);
        }
    }

    public void deixarDeSeguir(Usuario outro) {
        if (outro == null) {
            throw new IllegalArgumentException("Usuário não pode ser nulo.");
        }
        seguindo.remove(outro);
    }

    public int getQuantidadeSeguindo() {
        return seguindo.size();
    }
}
