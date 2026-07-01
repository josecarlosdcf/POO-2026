package exercicio5.poo.ufpb.br;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class GerenciadorDeRH implements GerenciadorRHInterface {

    private Map<String, Funcionario> quadroDeFuncionarios;
    private GravadorDeDados gravador;

    public GerenciadorDeRH() {
        this.quadroDeFuncionarios = new HashMap<>();
        this.gravador = new GravadorDeDados();
    }

    @Override
    public boolean contratarFuncionario(Funcionario f) throws SalarioInvalidoException {
        if (f.getSalario() <= 0) {
            throw new SalarioInvalidoException(
                    "Erro na contratação: O salário não pode ser menor ou igual a zero!");
        }
        if (f.getSalario() < 1412.00) {
            throw new SalarioInvalidoException(
                    "Erro na contratação: O salário de R$ " + f.getSalario() +
                            " está abaixo do mínimo exigido por lei.");
        }
        if (quadroDeFuncionarios.containsKey(f.getMatricula())) {
            return false; // matrícula já cadastrada
        }
        quadroDeFuncionarios.put(f.getMatricula(), f);
        System.out.println("Sucesso: Funcionário(a) " + f.getNome() + " contratado(a).");
        return true;
    }

    @Override
    public Collection<Funcionario> pesquisarPorCargo(String cargo) {
        Collection<Funcionario> resultado = new ArrayList<>();
        for (Funcionario f : quadroDeFuncionarios.values()) {
            if (f.getCargo().equalsIgnoreCase(cargo)) {
                resultado.add(f);
            }
        }
        return resultado;
    }

    @Override
    public boolean demitirFuncionario(String matricula) throws FuncionarioInexistenteException {
        if (!quadroDeFuncionarios.containsKey(matricula)) {
            throw new FuncionarioInexistenteException(
                    "Funcionário com matrícula '" + matricula + "' não encontrado.");
        }
        Funcionario demitido = quadroDeFuncionarios.remove(matricula);
        System.out.println("Funcionário(a) " + demitido.getNome() + " foi demitido(a).");
        return true;
    }

    @Override
    public void salvarDados() throws IOException {
        GravadorDeDados.salvarFuncionarios(quadroDeFuncionarios);
        System.out.println("Dados salvos com sucesso em '" + GravadorDeDados.ARQUIVO_FUNCIONARIOS + "'.");
    }

    @Override
    public void recuperarDados() throws IOException {
        quadroDeFuncionarios = GravadorDeDados.recuperarFuncionarios();
        System.out.println("Dados recuperados: " + quadroDeFuncionarios.size() + " funcionário(s) carregado(s).");
    }

    public void listaFuncionario() {
        if (quadroDeFuncionarios.isEmpty()) {
            System.out.println("O quadro de funcionários está vazio no momento.");
            return;
        }
        System.out.println("\n___ Lista de Funcionários da Empresa ___");
        for (Funcionario f : quadroDeFuncionarios.values()) {
            System.out.println(f);
        }
    }

    public Collection<Funcionario> getTodosFuncionarios() {
        return quadroDeFuncionarios.values();
    }
}
