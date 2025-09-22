package exercicio_3;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

         funcionarios.add(new Gerente("José da Silva", 18000));
         funcionarios.add(new Gerente("Mariana Sampaio", 18000));
         funcionarios.add(new Desenvolvedor("Vitória Duarte", 11900));
         funcionarios.add(new Desenvolvedor("Vitor Hugo", 11900));

        System.out.println("BÔNUS DOS FUNCIONÁRIOS: ");
        System.out.println("------------------------------------");

        for(Funcionario funcionario : funcionarios){
            System.out.printf("%s | Salário: R$ %.2f | Bônus: R$ %.2f%n",
                    funcionario.getNome(),
                    funcionario.getSalario(),
                    funcionario.calcularBonus());

        }

    }
}
