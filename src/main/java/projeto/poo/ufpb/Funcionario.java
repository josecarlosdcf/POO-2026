package projeto.poo.ufpb;

import java.util.Objects;

/** inicio do javaDOC
 *
 *
 *
 */

public class Funcionario {
    private String matricula;
    private String nome;
    private String cargo;
    private Double salario;


    public Funcionario(String matricula, String nome, String cargo, Double salario) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }
    public void aplicarAumento(double percentual) {
        this.salario += this.salario * (percentual / 100);
    }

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