package exercicio_1_2;

import java.util.ArrayList;

public class Mercado {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void addProdutos(Produto produto){
        this.produtos.add(produto);
    }

    //verifica se a lista está vazia, se estiver avisa e sai
    public void listarProdutos(){
        if(this.produtos.isEmpty()){
            System.out.println("Não há produtos no mercado!");
            return;

        }
        //forEach com lambda
        produtos.forEach(Produto::exibirProduto);
    }

}






