package exercicio_8;

public class ValidacaoFrete {
    public static void validarCep(String cep) {
        if (cep == null || !cep.matches("\\d{5}-?\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido: " + cep);
        }
    }

    public static boolean ehRegiaoNorte(String cep) {
        validarCep(cep);
        // Exemplo: CEPs da Região Norte do Brasil começam com 6
        return cep.startsWith("6");
    }
}
