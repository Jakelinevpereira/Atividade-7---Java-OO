package exercicio_5;

import java.math.BigDecimal;

public class PagamentoMain {
    public static void main(String[] args) {
        FormaDePagamento[] pagamentos = {
                new CartaoCredito("1234567890123456"),   // válido
                new Boleto("12345678901234567890123456789012345678901234567"), // válido
                new Pix("email@exemplo.com")             // válido
        };

        for (FormaDePagamento pagamento : pagamentos) {
            try {
                pagamento.processarPagamento(new BigDecimal("150.00"));
            } catch (PagamentoInvalidoException e) {
                System.err.println("Erro no pagamento: " + e.getMessage());
            }
        }

        // Exemplo de erro proposital
        try {
            FormaDePagamento cartaoInvalido = new CartaoCredito("123"); // inválido
            cartaoInvalido.processarPagamento(new BigDecimal("200.00"));
        } catch (PagamentoInvalidoException e) {
            System.err.println("Erro no pagamento: " + e.getMessage());
        }
    }
}

