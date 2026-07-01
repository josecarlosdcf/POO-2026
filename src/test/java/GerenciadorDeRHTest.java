
import exercicio5.poo.ufpb.br.Funcionario;
import exercicio5.poo.ufpb.br.FuncionarioInexistenteException;
import exercicio5.poo.ufpb.br.GerenciadorDeRH;
import exercicio5.poo.ufpb.br.SalarioInvalidoException;

import java.io.IOException;
import java.util.Collection;

public class GerenciadorDeRHTest {

    public static void main(String[] args) {
        GerenciadorDeRH rh = new GerenciadorDeRH();

        System.out.println("=== TESTE 1: Recuperar dados salvos anteriormente ===");
        try {
            rh.recuperarDados();
        } catch (IOException e) {
            System.out.println("Nenhum dado anterior encontrado. Iniciando sistema vazio.");
        }

        System.out.println("\n=== TESTE 2: Contratar funcionários válidos ===");
        try {
            boolean r1 = rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));
            boolean r2 = rh.contratarFuncionario(new Funcionario("002", "Carlos Souza", "Analista", 4000.00));
            boolean r3 = rh.contratarFuncionario(new Funcionario("003", "Beatriz Santos", "Gerente", 8000.00));
            System.out.println("Contratar Ana Lima (001):      " + (r1 ? "OK" : "FALHOU"));
            System.out.println("Contratar Carlos Souza (002):  " + (r2 ? "OK" : "FALHOU"));
            System.out.println("Contratar Beatriz Santos (003):" + (r3 ? "OK" : "FALHOU"));
        } catch (SalarioInvalidoException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 3: Contratar com matrícula duplicada ===");
        try {
            boolean duplicado = rh.contratarFuncionario(new Funcionario("001", "João Silva", "Diretor", 10000.00));
            System.out.println("Matrícula duplicada bloqueada: " + (!duplicado ? "OK" : "ERRO"));
        } catch (SalarioInvalidoException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 4: Contratar com salário inválido ===");
        try {
            rh.contratarFuncionario(new Funcionario("004", "Pedro Melo", "Estagiário", 500.00));
            System.out.println("ERRO - deveria lançar exceção!");
        } catch (SalarioInvalidoException e) {
            System.out.println("Exceção capturada corretamente: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 5: Pesquisar por cargo 'Analista' ===");
        Collection<Funcionario> analistas = rh.pesquisarPorCargo("Analista");
        if (analistas.isEmpty()) {
            System.out.println("  Nenhum analista encontrado.");
        } else {
            for (Funcionario f : analistas) {
                System.out.println("  " + f);
            }
        }

        System.out.println("\n=== TESTE 6: Demitir funcionário existente ===");
        try {
            rh.demitirFuncionario("002");
        } catch (FuncionarioInexistenteException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 7: Demitir funcionário inexistente ===");
        try {
            rh.demitirFuncionario("999");
            System.out.println("ERRO - deveria lançar exceção!");
        } catch (FuncionarioInexistenteException e) {
            System.out.println("Exceção capturada corretamente: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 8: Listar quadro atual ===");
        rh.listaFuncionario();

        System.out.println("\n=== TESTE 9: Salvar dados em arquivo ===");
        try {
            rh.salvarDados();
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }

        System.out.println("\n=== TESTE 10: Recuperar dados em nova instância ===");
        GerenciadorDeRH rh2 = new GerenciadorDeRH();
        try {
            rh2.recuperarDados();
            rh2.listaFuncionario();
        } catch (IOException e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }

        System.out.println("\n=== Todos os testes concluídos! ===");
    }
}

