import org.junit.jupiter.api.*;
import projeto.poo.ufpb.Funcionario;
import projeto.poo.ufpb.FuncionarioInexistenteException;
import projeto.poo.ufpb.GerenciadorDeRH;
import projeto.poo.ufpb.SalarioInvalidoException;

import java.io.IOException;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes JUnit 5 para {@link GerenciadorDeRH}.
 * Cobre cadastro, pesquisa, remoção e persistência.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class GerenciadorDeRHJUnitTest {

    private GerenciadorDeRH rh;

    @BeforeEach
    void setUp() {
        rh = new GerenciadorDeRH();
    }

    // ─────────────────────────────────────────────────────────────
    // TESTES DE CADASTRO
    // ─────────────────────────────────────────────────────────────

    @Test
    @Order(1)
    @DisplayName("Deve contratar funcionário com salário válido")
    void testContratarFuncionarioValido() throws SalarioInvalidoException {
        Funcionario f = new Funcionario("001", "Ana Lima", "Analista", 3500.00);
        boolean resultado = rh.contratarFuncionario(f);
        assertTrue(resultado, "Deveria retornar true ao contratar funcionário válido");
    }

    @Test
    @Order(2)
    @DisplayName("Não deve contratar funcionário com matrícula duplicada")
    void testContratarMatriculaDuplicada() throws SalarioInvalidoException {
        rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));
        boolean resultado = rh.contratarFuncionario(new Funcionario("001", "Carlos", "Gerente", 5000.00));
        assertFalse(resultado, "Deveria retornar false para matrícula já cadastrada");
    }

    @Test
    @Order(3)
    @DisplayName("Deve lançar SalarioInvalidoException para salário abaixo do mínimo")
    void testContratarSalarioAbaixoMinimo() {
        Funcionario f = new Funcionario("002", "Pedro Melo", "Estagiário", 500.00);
        assertThrows(SalarioInvalidoException.class,
                () -> rh.contratarFuncionario(f),
                "Deveria lançar SalarioInvalidoException para salário abaixo do mínimo");
    }

    @Test
    @Order(4)
    @DisplayName("Deve lançar SalarioInvalidoException para salário zero ou negativo")
    void testContratarSalarioZero() {
        Funcionario f = new Funcionario("003", "Joana", "Vendedora", 0.0);
        assertThrows(SalarioInvalidoException.class,
                () -> rh.contratarFuncionario(f));
    }

    // ─────────────────────────────────────────────────────────────
    // TESTES DE PESQUISA
    // ─────────────────────────────────────────────────────────────

    @Test
    @Order(5)
    @DisplayName("Deve retornar funcionários do cargo pesquisado")
    void testPesquisarPorCargo() throws SalarioInvalidoException {
        rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));
        rh.contratarFuncionario(new Funcionario("002", "Carlos Souza", "Analista", 4000.00));
        rh.contratarFuncionario(new Funcionario("003", "Beatriz", "Gerente", 8000.00));

        Collection<Funcionario> analistas = rh.pesquisarPorCargo("Analista");
        assertEquals(2, analistas.size(), "Deveria encontrar 2 analistas");
    }

    @Test
    @Order(6)
    @DisplayName("Deve retornar coleção vazia para cargo inexistente")
    void testPesquisarCargoInexistente() throws SalarioInvalidoException {
        rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));

        Collection<Funcionario> resultado = rh.pesquisarPorCargo("Diretor");
        assertTrue(resultado.isEmpty(), "Deveria retornar coleção vazia para cargo não encontrado");
    }

    // ─────────────────────────────────────────────────────────────
    // TESTES DE REMOÇÃO
    // ─────────────────────────────────────────────────────────────

    @Test
    @Order(7)
    @DisplayName("Deve demitir funcionário existente com sucesso")
    void testDemitirFuncionarioExistente() throws SalarioInvalidoException, FuncionarioInexistenteException {
        rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));
        boolean resultado = rh.demitirFuncionario("001");
        assertTrue(resultado, "Deveria retornar true ao demitir funcionário existente");
    }

    @Test
    @Order(8)
    @DisplayName("Deve lançar FuncionarioInexistenteException ao demitir matrícula inválida")
    void testDemitirFuncionarioInexistente() {
        assertThrows(FuncionarioInexistenteException.class,
                () -> rh.demitirFuncionario("999"),
                "Deveria lançar FuncionarioInexistenteException para matrícula inexistente");
    }

    // ─────────────────────────────────────────────────────────────
    // TESTE DE PERSISTÊNCIA
    // ─────────────────────────────────────────────────────────────

    @Test
    @Order(9)
    @DisplayName("Deve salvar e recuperar funcionários corretamente")
    void testPersistencia() throws SalarioInvalidoException, IOException {
        rh.contratarFuncionario(new Funcionario("001", "Ana Lima", "Analista", 3500.00));
        rh.contratarFuncionario(new Funcionario("002", "Carlos Souza", "Gerente", 8000.00));
        rh.salvarDados();

        GerenciadorDeRH rh2 = new GerenciadorDeRH();
        rh2.recuperarDados();

        Collection<Funcionario> todos = rh2.getTodosFuncionarios();
        assertEquals(2, todos.size(), "Deveria recuperar 2 funcionários do arquivo");
    }
}
