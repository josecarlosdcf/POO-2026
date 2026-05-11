package projeto.poo.ufpb;

import java.util.InputMismatchException;
import java.util.Scanner;

public class RodaRH {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        GerenciadorDeRH sistemaRH = new GerenciadorDeRH();
        boolean continuar = true;

        System.out.println("=== Bem-vindo ao Sistema de RH da Empresa ===");

        while (continuar) {
            try {
                System.out.println("\nEscolha uma opção:");
                System.out.println("1 - Contratar Novo Funcionário");
                System.out.println("2 - Listar Quadro de Funcionários");
                System.out.println("3 - Sair");
                System.out.print("Opção: ");

                int opcao = leitor.nextInt();
                leitor.nextLine(); // Limpa o buffer do teclado

                if (opcao == 1) {
                    System.out.print("Digite a Matrícula: ");
                    String matricula = leitor.nextLine();

                    System.out.print("Digite o Nome: ");
                    String nome = leitor.nextLine();

                    System.out.print("Digite o Cargo: ");
                    String cargo = leitor.nextLine();

                    System.out.print("Digite o Salário: ");
                    double salario = leitor.nextDouble();
                    leitor.nextLine(); // Limpa o buffer

                    // Criamos o objeto
                    Funcionario novoFunc = new Funcionario(matricula, nome, cargo, salario);

                    // Tentamos adicionar ao sistema (este método pode lançar SalarioInvalidoException)
                    sistemaRH.contratarFuncionario(novoFunc);

                } else if (opcao == 2) {
                    sistemaRH.listaFuncionario();
                } else if (opcao == 3) {
                    continuar = false;
                    System.out.println("Encerrando o sistema...");
                } else {
                    System.out.println("Opção inválida!");
                }

            } catch (SalarioInvalidoException e) {
                // Captura o erro de salário que criamos no Passo 1
                System.err.println("ALERTA DE NEGÓCIO: " + e.getMessage());
            } catch (InputMismatchException e) {
                // Captura erro se o utilizador digitar texto onde devia ser número
                System.err.println("ERRO DE ENTRADA: Você deve digitar um valor numérico para salário/opção.");
                leitor.nextLine(); // Limpa o buffer para evitar loop infinito de erro
            } catch (Exception e) {
                // Captura qualquer outro erro inesperado
                System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
            }
        }

        leitor.close();
        System.out.println("Sistema finalizado com sucesso.");
    }
}