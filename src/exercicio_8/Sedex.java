package exercicio_8;

import java.math.BigDecimal;

public class Sedex implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        ValidacaoFrete.validarCep(pedido.getCepDestino());
        // Lógica de cálculo do SEDEX: valor fixo + adicional para Região Norte
        BigDecimal valorBase = new BigDecimal("25.00");
        if (ValidacaoFrete.ehRegiaoNorte(pedido.getCepDestino())) {
            valorBase = valorBase.add(new BigDecimal("15.00"));
        }
        return valorBase;
    }
}

