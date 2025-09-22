package exercicio_6;

import java.math.BigDecimal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public final class Carrinho {

    private final List<ItemCarrinho> itens;
    private final Dinheiro cupomDesconto;

    public Carrinho() {
        this.itens = Collections.emptyList();
        this.cupomDesconto = Dinheiro.ZERO_BRL;
    }

    private Carrinho(List<ItemCarrinho> itens, Dinheiro cupomDesconto) {
        this.itens = List.copyOf(itens); // lista imutável
        this.cupomDesconto = cupomDesconto;
    }

    public List<ItemCarrinho> getItens() {
        return new ArrayList<>(itens);
    }

    public Dinheiro getCupomDesconto() {
        return cupomDesconto;
    }

    public Dinheiro getSubtotal() {
        return itens.stream()
                .map(ItemCarrinho::getSubtotal)
                .reduce(Dinheiro.ZERO_BRL, Dinheiro::adicionar);
    }

    public Dinheiro getTotal() {
        Dinheiro total = getSubtotal().subtrair(cupomDesconto);
        return total;
    }

    public Carrinho adicionarItem(Produto produto, int quantidade) {
        Optional<ItemCarrinho> itemExistente = itens.stream()
                .filter(item -> item.getProduto().equals(produto))
                .findFirst();

        List<ItemCarrinho> novaLista;
        if (itemExistente.isPresent()) {
            ItemCarrinho itemAntigo = itemExistente.get();
            int novaQuantidade = itemAntigo.getQuantidade() + quantidade;
            ItemCarrinho novoItem = new ItemCarrinho(produto, novaQuantidade);
            novaLista = itens.stream()
                    .map(item -> item.equals(itemAntigo) ? novoItem : item)
                    .collect(Collectors.toList());
        } else {
            novaLista = new ArrayList<>(itens);
            novaLista.add(new ItemCarrinho(produto, quantidade));
        }
        return new Carrinho(novaLista, this.cupomDesconto);
    }

    public Carrinho removerItem(Produto produto) {
        List<ItemCarrinho> novaLista = itens.stream()
                .filter(item -> !item.getProduto().equals(produto))
                .collect(Collectors.toList());
        return new Carrinho(novaLista, this.cupomDesconto);
    }

    public Carrinho aplicarCupom(BigDecimal valorCupom) {
        if (valorCupom.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Cupom não pode ser negativo.");
        }

        Dinheiro subtotal = this.getSubtotal();
        Dinheiro descontoMaximo = subtotal.aplicarDescontoPercentual(30);

        Dinheiro cupomAplicado = Dinheiro.of(valorCupom, Moeda.BRL);
        if (cupomAplicado.getValor().compareTo(descontoMaximo.getValor()) > 0) {
            cupomAplicado = descontoMaximo;
        }

        return new Carrinho(this.itens, cupomAplicado);
    }
}
