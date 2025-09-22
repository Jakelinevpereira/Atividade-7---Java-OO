package exercicio_7;

import java.util.Objects;

public class Produto implements Identificavel<String> {
    private final String id;
    private String nome;
    private double preco;

    public Produto(String id, String nome, double preco) {
        this.id = Objects.requireNonNull(id);
        this.nome = nome;
        this.preco = preco;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto{" + "id='" + id + '\'' + ", nome='" + nome + '\'' + ", preco=" + preco + '}';
    }
}
