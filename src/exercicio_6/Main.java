package exercicio_6;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("1", "Camiseta", Dinheiro.of(BigDecimal.valueOf(50), Moeda.BRL));
        Produto p2 = new Produto("2", "Tênis", Dinheiro.of(BigDecimal.valueOf(200), Moeda.BRL));

        Carrinho carrinho = new Carrinho()
                .adicionarItem(p1, 2)
                .adicionarItem(p2, 1);

        System.out.println("Subtotal: " + carrinho.getSubtotal());

        Carrinho comCupom = carrinho.aplicarCupom(BigDecimal.valueOf(20)); // teste os descontos
        System.out.println("Cupom aplicado: " + comCupom.getCupomDesconto());
        System.out.println("Total final: " + comCupom.getTotal());
    }
}

