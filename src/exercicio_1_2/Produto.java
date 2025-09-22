package exercicio_1_2;

public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if(nome == null || nome.isBlank()){  //verifica se o nome é nulo ou se está vazio
            throw new IllegalArgumentException("O nome não pode ser nulo ou vazio");
        }else{
            this.nome = nome;
        }

    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco < 0){
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if(quantidadeEmEstoque < 0){
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa");
        }
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    @Override
    public String toString() {
        return String.format("Produto: %s | Preço: R$ %.2f | Quantidade em estoque: %d unidades",
                getNome(), getPreco(), getQuantidadeEmEstoque());
    }

    public void exibirProduto() {
        System.out.println(this.toString()); // chama o to String
    }

    public void aplicarDesconto(double porcentagem){
        if(porcentagem < 0 || porcentagem > 50){
            throw new IllegalArgumentException("Desconto inválido! Deve estar entre 0% e 50%.");
        }
        double desconto = this.preco * (porcentagem / 100);
        this.preco -= desconto;
    }

}
