package exercicio8.poo.ufpb.br.Controller;

import exercicio8.poo.ufpb.br.Funcionario;
import exercicio8.poo.ufpb.br.FuncionarioInexistenteException;

import java.io.IOException;
import java.util.Collection;

/**
 * Controller que conecta a interface gráfica ao {@link exercicio8.poo.ufpb.br.GerenciadorDeRH}.
 * Todas as operações de negócio passam por aqui.
 */
public class RHController {

    private final exercicio8.poo.ufpb.br.GerenciadorDeRH gerenciador;

    public RHController() {
        this.gerenciador = new exercicio8.poo.ufpb.br.GerenciadorDeRH();
        // Tenta carregar dados salvos ao iniciar
        try {
            gerenciador.recuperarDados();
        } catch (IOException e) {
            // Sem dados anteriores, começa vazio
        }
    }

    /**
     * Cadastra um novo funcionário.
     *
     * @return mensagem de sucesso ou erro para exibir na tela
     */
    public String cadastrar(String matricula, String nome, String cargo, String salarioStr) {
        try {
            double salario = Double.parseDouble(salarioStr.replace(",", "."));
            exercicio8.poo.ufpb.br.Funcionario f = new exercicio8.poo.ufpb.br.Funcionario(matricula.trim(), nome.trim(), cargo.trim(), salario);
            boolean ok = gerenciador.contratarFuncionario(f);
            if (ok) {
                return "✅ Funcionário '" + nome + "' cadastrado com sucesso!";
            } else {
                return "⚠️ Matrícula '" + matricula + "' já está cadastrada.";
            }
        } catch (exercicio8.poo.ufpb.br.SalarioInvalidoException e) {
            return "❌ Erro: " + e.getMessage();
        } catch (NumberFormatException e) {
            return "❌ Salário inválido. Use apenas números (ex: 2500.00)";
        }
    }

    /**
     * Pesquisa funcionários por cargo.
     *
     * @return coleção de funcionários encontrados
     */
    public Collection<exercicio8.poo.ufpb.br.Funcionario> pesquisarPorCargo(String cargo) {
        return gerenciador.pesquisarPorCargo(cargo.trim());
    }

    /**
     * Demite um funcionário pela matrícula.
     *
     * @return mensagem de sucesso ou erro para exibir na tela
     */
    public String demitir(String matricula) {
        try {
            gerenciador.demitirFuncionario(matricula.trim());
            return "✅ Funcionário com matrícula '" + matricula + "' removido com sucesso.";
        } catch (FuncionarioInexistenteException e) {
            return "❌ Erro: " + e.getMessage();
        }
    }

    /**
     * Salva os dados em arquivo.
     *
     * @return mensagem de resultado
     */
    public String salvar() {
        try {
            gerenciador.salvarDados();
            return "✅ Dados salvos com sucesso!";
        } catch (IOException e) {
            return "❌ Erro ao salvar: " + e.getMessage();
        }
    }

    /**
     * Retorna todos os funcionários para exibição na tabela.
     */
    public Collection<Funcionario> listarTodos() {
        return gerenciador.getTodosFuncionarios();
    }
}
