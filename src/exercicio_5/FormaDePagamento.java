package exercicio_5;

import java.math.BigDecimal;

public abstract class FormaDePagamento {

    public abstract void validarPagamento() throws PagamentoInvalidoException;

    public abstract void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException;
}
