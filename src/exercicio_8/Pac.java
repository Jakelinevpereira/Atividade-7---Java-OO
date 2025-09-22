package exercicio_8;

import java.math.BigDecimal;
import java.math.RoundingMode; // Adicione esta linha

public class Pac implements CalculadoraFrete {
    @Override
    public BigDecimal calcular(Pedido pedido) {
        ValidacaoFrete.validarCep(pedido.getCepDestino());
        BigDecimal valorBase = new BigDecimal("10.00");
        BigDecimal taxa = pedido.getValorTotal().multiply(new BigDecimal("0.05")); // 5%
        BigDecimal freteTotal = valorBase.add(taxa);

        // Formata para duas casas decimais usando arredondamento bancário (HALF_EVEN)
        return freteTotal.setScale(2, RoundingMode.HALF_EVEN);
    }
}
