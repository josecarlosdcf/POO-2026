package projeto.poo.ufpb;

import java.util.Objects;

public class Funcionario {
    private String matricula;
    private String nome;
    private String cargo;
    private Double salario;

    // 1. Construtor (como criamos o objeto)
    public Funcionario(String matricula, String nome, String cargo, Double salario) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    // 2. Método extra (regra de negócio)
    public void aplicarAumento(double percentual) {
        this.salario += this.salario * (percentual / 100);
    }

    // 3. Getters e Setters (para acessar e modificar os atributos privados)
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    // 4. equals e hashCode (usando APENAS a matricula para identificar se é a mesma pessoa)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(matricula, that.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricula);
    }

    // 5. toString (como o objeto será impresso no console)
    @Override
    public String toString() {
        return "Funcionario [" +
                "Matrícula: '" + matricula + '\'' +
                ", Nome: '" + nome + '\'' +
                ", Cargo: '" + cargo + '\'' +
                ", Salário: R$ " + salario +
                ']';
    }
}