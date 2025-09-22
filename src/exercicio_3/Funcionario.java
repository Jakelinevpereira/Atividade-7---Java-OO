package exercicio_3;

import java.math.BigDecimal;

public abstract class Funcionario {
    protected String nome;
    protected BigDecimal salario;

    public Funcionario(String nome, double salario) {
       setNome(nome);
       setSalario(salario);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario <= 0){
            throw new IllegalArgumentException("O salário deve ser positivo!");
        }
        this.salario = BigDecimal.valueOf(salario);
    }

    public abstract BigDecimal calcularBonus();


    @Override
    public String toString() {
        return "Funcionario: " +
                "nome='" + nome + '\'' +
                ", salario=" + salario +
                '}';
    }
}
