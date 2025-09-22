package exercicio_8;

import java.math.BigDecimal;
import java.util.Objects;

public class Pedido {
    private final String cepDestino;
    private final BigDecimal valorTotal;

    public Pedido(String cepDestino, BigDecimal valorTotal) {
        this.cepDestino = Objects.requireNonNull(cepDestino, "CEP de destino não pode ser nulo.");
        this.valorTotal = Objects.requireNonNull(valorTotal, "Valor total não pode ser nulo.");
    }

    public String getCepDestino() {
        return cepDestino;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public BigDecimal calcularFrete(CalculadoraFrete calculadora) {
        return calculadora.calcular(this);
    }
}
