package projeto.poo.ufpb;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeRH {
    private List<Funcionario> quadroDeFuncionarios;

    public GerenciadorDeRH(){
        this.quadroDeFuncionarios = new ArrayList<>();
    }
    public void contratarFuncionario(Funcionario f) throws SalarioInvalidoException{
        if(f.getSalario() <= 0){
            throw new SalarioInvalidoException("Erro na contratação: O salario nao pode ser menor ou igual a zero!!");

        }
        if(f.getSalario() < 1412.00){
            throw new SalarioInvalidoException("erro na contratação: O salario de R$ " + f.getSalario() + " esta abaixo do minimo exigido por lei.");
        }
        quadroDeFuncionarios.add(f);
        System.out.println("Sucesso: Funcionario(a) " + f.getNome() + "contratado(a)");
    }
    public void listaFuncionario(){
        if(quadroDeFuncionarios.isEmpty()){
            System.out.println("O quadro dos funcionarios esta vazio no momento");

        } else {
            System.out.println("\n___Lista de funcionarios da empresa___");

        }
        for(Funcionario f : quadroDeFuncionarios){
            System.out.println(f.toString());
        }
    }

}
