package exercicio8.poo.ufpb.br;

import java.util.Collection;
import java.io.IOException;


public interface GerenciadorRHInterface {


    public boolean contratarFuncionario(Funcionario f) throws SalarioInvalidoException;


    public Collection<Funcionario> pesquisarPorCargo(String cargo);


    public boolean demitirFuncionario(String matricula) throws FuncionarioInexistenteException;


    public void salvarDados() throws IOException;


    public void recuperarDados() throws IOException;
}
