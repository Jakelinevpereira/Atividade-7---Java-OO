package exercicio_1_2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Mercado mercado = new Mercado();

        //Criando uma lista de produtos
        Produto[] produto = {
        new Produto("Arroz", 6.99, 25),
        new Produto("Feijão", 8.99, 15),
        new Produto("Cerveja", 5.49, 20),
        new Produto("Iogurte", 12.99, 10),
        new Produto("Azeite", 26.99, 5),
        new Produto("Macarrão", 5.99, 10),
        new Produto("Sabão", 16.99, 5),
        new Produto("Café", (double)16.0F, 25),
        new Produto("Creme dental", 13.99, 5),
        new Produto("Sabonete", 4.99, 10),
        new Produto("Fubá", 8.99, 5),
        new Produto("Margarina", 14.99, 5),
        new Produto("Azeitonas", 9.99, 10),
        new Produto("Biscoito", 6.99, 5),

        //Testar produtos com nome vazio ou nulo:
        //new Produto("", 6.99, 5),
        //new Produto("Detergente", -6.99, 5),
        //new Produto("Pipoca", 6.99, -5),
        };

        //adiciona todos os produtos da lista
        for (Produto prod : produto){
            mercado.addProdutos(prod);
        }

        System.out.println("Lista de produtos do mercado: ");
        System.out.println("----------------------------------------");
        mercado.listarProdutos();

        //Buscando através do índice 5 o produto que vai receber o desconto pois é um Array
        System.out.printf("Preço antes do desconto: R$ %.2f\n", produto[5].getPreco());

        //Testando com desconto válido
        produto[5].aplicarDesconto(10);

        //Testando com desconto inválido
       //produto[5].aplicarDesconto(70);
        System.out.printf("Preço depois de 20%% de desconto: R$ %.2f\n", produto[5].getPreco());




    }
}