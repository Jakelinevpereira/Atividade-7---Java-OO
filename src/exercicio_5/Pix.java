package exercicio_5;

import java.math.BigDecimal;

public class Pix extends FormaDePagamento{
    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        if (chavePix == null || chavePix.isBlank()) {
            throw new PagamentoInvalidoException("Chave Pix inválida!");
        }
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        System.out.println("Pagamento de R$" + valor + " realizado via Pix para chave" + chavePix);
    }
}