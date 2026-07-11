# Mini Sistema com Persistência — Gerenciador de RH

## Descrição

Sistema de gerenciamento de recursos humanos em Java (POO — UFPB).
Permite **cadastrar**, **pesquisar** e **demitir** funcionários,
com **persistência em arquivo** e **interface gráfica Swing**.

## Estrutura do Projeto

```
src/projeto/poo/ufpb/
├── GerenciadorRHInterface.java           # Interface com Javadoc
├── GerenciadorDeRH.java                  # Implementa a interface (usa Map)
├── Funcionario.java                      # Entidade (Serializable)
├── SalarioInvalidoException.java         # Exceção de salário
├── FuncionarioInexistenteException.java  # Exceção de remoção
├── GravadorDeDados.java                  # Persistência (IOException)
│
├── controller/
│   └── RHController.java                 # Liga a UI ao GerenciadorDeRH
│
└── ui/
    └── FrontEnd.java                     # JFrame — tela principal com menu e botões

test/projeto/poo/ufpb/
└── GerenciadorDeRHJUnitTest.java         # Testes JUnit 5 (9 casos de teste)
```

## Como Compilar e Executar

```bash
# Compilar
javac -d out src/projeto/poo/ufpb/*.java \
             src/projeto/poo/ufpb/controller/*.java \
             src/projeto/poo/ufpb/ui/*.java

# Rodar a interface gráfica
java -cp out projeto.poo.ufpb.ui.FrontEnd
```

## Funcionalidades da Interface Gráfica

- **Menu Funcionário** → Cadastrar / Pesquisar / Apagar / Salvar / Sair
- **Botões** na toolbar para as mesmas operações
- **Tabela** central com todos os funcionários carregados
- **Barra de status** com feedback de cada operação
