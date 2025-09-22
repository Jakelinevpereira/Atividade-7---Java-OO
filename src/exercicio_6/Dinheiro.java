package exercicio_6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class Dinheiro {
    public static final Dinheiro ZERO_BRL = new Dinheiro(BigDecimal.ZERO, Moeda.BRL);

    private final BigDecimal valor;   // não pode ser static
    private final Moeda moeda;

    private Dinheiro(BigDecimal valor, Moeda moeda) {
        if (valor == null || moeda == null) {
            throw new IllegalArgumentException("Valor e moeda não podem ser nulos.");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo.");
        }
        this.valor = valor.setScale(2, RoundingMode.HALF_EVEN); // arredondamento bancário
        this.moeda = moeda;
    }

    // 🔹 Método de fábrica estático
    public static Dinheiro of(BigDecimal valor, Moeda moeda) {
        return new Dinheiro(valor, moeda);
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Moeda getMoeda() {
        return moeda;
    }

    public Dinheiro adicionar(Dinheiro outro) {
        validarMesmaMoeda(outro);
        return new Dinheiro(this.valor.add(outro.valor), moeda);
    }

    public Dinheiro subtrair(Dinheiro outro) {
        validarMesmaMoeda(outro);
        BigDecimal novoValor = this.valor.subtract(outro.valor);
        if (novoValor.compareTo(BigDecimal.ZERO) < 0) {
            return ZERO_BRL;
        }
        return new Dinheiro(novoValor, moeda);
    }

    public Dinheiro multiplicar(int fator) {
        return new Dinheiro(this.valor.multiply(BigDecimal.valueOf(fator)), moeda);
    }

    public Dinheiro aplicarDescontoPercentual(int percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Percentual inválido.");
        }
        BigDecimal desconto = valor.multiply(BigDecimal.valueOf(percentual))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_EVEN);
        return new Dinheiro(desconto, moeda);
    }

    private void validarMesmaMoeda(Dinheiro outro) {
        if (!this.moeda.equals(outro.moeda)) {
            throw new IllegalArgumentException("Moedas diferentes não podem ser combinadas.");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dinheiro)) return false;
        Dinheiro dinheiro = (Dinheiro) o;
        return valor.equals(dinheiro.valor) && moeda == dinheiro.moeda;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, moeda);
    }

    @Override
    public String toString() {
        return moeda.getSimbolo() + " " + valor;
    }
}
