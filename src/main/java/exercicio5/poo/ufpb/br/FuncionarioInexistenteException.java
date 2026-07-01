package exercicio5.poo.ufpb.br;


public class FuncionarioInexistenteException extends Exception {

    public FuncionarioInexistenteException() {
        super("Funcionário não encontrado no quadro da empresa.");
    }

    public FuncionarioInexistenteException(String msg) {
        super(msg);
    }
}
