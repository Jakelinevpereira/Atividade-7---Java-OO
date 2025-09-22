package exercicio_6;

import java.util.Objects;

    public final class Produto {
        private final String id;
        private final String nome;
        private final Dinheiro preco;

        public Produto(String id, String nome, Dinheiro preco) {
            if (id == null || nome == null || preco == null) {
                throw new IllegalArgumentException("Campos não podem ser nulos.");
            }
            this.id = id;
            this.nome = nome;
            this.preco = preco;
        }

        public String getId() {
            return id;
        }

        public String getNome() {
            return nome;
        }

        public Dinheiro getPreco() {
            return preco;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Produto)) return false;
            Produto produto = (Produto) o;
            return id.equals(produto.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }

