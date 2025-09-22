package exercicio_5;

import java.math.BigDecimal;

class Boleto extends FormaDePagamento{

    private String numeroBoleto;

    public Boleto(String numeroCartao) {
        this.numeroBoleto = numeroBoleto;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        if (numeroBoleto == null || numeroBoleto.length() != 47) {
            throw new PagamentoInvalidoException("Número de boleto inválido! Deve ter 47 dígitos.");
        }
    }

    @Override
    public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        System.out.println("Pagamento de R$" + valor + " realizado no boleto " + numeroBoleto);
    }
}

