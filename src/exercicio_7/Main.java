package exercicio_7;

public class Main {
    public static void main(String[] args) {
        // Exemplo com Produto (ID String)
        System.out.println("--- Repositório de Produtos ---");
        IRepository<Produto, String> produtoRepository = new InMemoryRepository<>();

        Produto tv = new Produto("TV001", "Smart TV", 2500.00);
        Produto geladeira = new Produto("GEL002", "Geladeira", 4000.00);

        produtoRepository.salvar(tv);
        produtoRepository.salvar(geladeira);

        System.out.println("Lista de todos os produtos: " + produtoRepository.listarTodos());
        System.out.println("Buscando TV001: " + produtoRepository.buscarPorId("TV001"));

        produtoRepository.remover("GEL002");
        System.out.println("Lista após remover Geladeira: " + produtoRepository.listarTodos());

        try {
            produtoRepository.remover("ID_INEXISTENTE");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }

        System.out.println("\n--- Repositório de Funcionários ---");
        IRepository<Funcionario, Integer> funcionarioRepository = new InMemoryRepository<>();

        Funcionario joao = new Funcionario(1, "João", "Desenvolvedor");
        Funcionario maria = new Funcionario(2, "Maria", "Gerente");

        funcionarioRepository.salvar(joao);
        funcionarioRepository.salvar(maria);

        System.out.println("Lista de todos os funcionários: " + funcionarioRepository.listarTodos());
        System.out.println("Buscando funcionário 1: " + funcionarioRepository.buscarPorId(1));

        funcionarioRepository.remover(1);
        System.out.println("Lista após remover João: " + funcionarioRepository.listarTodos());
    }
}
