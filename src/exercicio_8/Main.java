package exercicio_8;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // Pedido de exemplo (para o Rio de Janeiro)
        Pedido pedido1 = new Pedido("20000-000", new BigDecimal("150.00"));

        // Pedido de exemplo (para o Amazonas)
        Pedido pedido2 = new Pedido("69000-000", new BigDecimal("250.00"));

        // ----------------------------------------------------
        // Demonstração da troca de estratégia em tempo de execução
        System.out.println("--- Pedido 1 (CEP: " + pedido1.getCepDestino() + ", Valor: " + pedido1.getValorTotal() + ") ---");

        // Estratégia 1: SEDEX
        CalculadoraFrete sedex = new Sedex();
        System.out.println("Frete SEDEX: " + pedido1.calcularFrete(sedex));

        // Estratégia 2: PAC
        CalculadoraFrete pac = new Pac();
        System.out.println("Frete PAC: " + pedido1.calcularFrete(pac));

        // Estratégia 3: Retirada na Loja
        CalculadoraFrete retirada = new RetiradaNaLoja();
        System.out.println("Frete Retirada na Loja: " + pedido1.calcularFrete(retirada));

        // ----------------------------------------------------
        // Demonstração da Estratégia Promocional com Lambda

        // Frete grátis para pedidos acima de R$ 200,00
        CalculadoraFrete freteGratisLambda = (pedido) -> {
            if (pedido.getValorTotal().compareTo(new BigDecimal("200.00")) > 0) {
                System.out.println("Aplicando frete grátis promocional!");
                return BigDecimal.ZERO;
            } else {
                System.out.println("Valor do pedido não atinge o frete grátis promocional. Usando PAC.");
                return new Pac().calcular(pedido);
            }
        };

        System.out.println("\n--- Demonstração com Estratégia Lambda ---");

        // Usando a lambda para o Pedido 1 (não se qualifica para frete grátis)
        System.out.println("Frete para Pedido 1: " + pedido1.calcularFrete(freteGratisLambda));

        // Usando a lambda para o Pedido 2 (se qualifica para frete grátis)
        System.out.println("Frete para Pedido 2: " + pedido2.calcularFrete(freteGratisLambda));

        // ----------------------------------------------------
        // Demonstração de validação de CEP inválido
        System.out.println("\n--- Validação de CEP ---");
        try {
            Pedido pedidoInvalido = new Pedido("abc-123", new BigDecimal("100.00"));
            pac.calcular(pedidoInvalido);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
