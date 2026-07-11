package exercicio8.poo.ufpb.br.Ui;
import exercicio8.poo.ufpb.br.Funcionario;
import exercicio8.poo.ufpb.br.Controller.RHController;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Collection;

public class FrontEnd extends JFrame {

    private final RHController controller;

    private final DefaultTableModel tableModel;
    private final JTable tabelaFuncionarios;
    private final JLabel statusLabel;

    public FrontEnd() {
        this.controller = new RHController();

        setTitle("Sistema de RH — UFPB");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();

        JMenu menuFuncionario = new JMenu("Funcionário");

        JMenuItem itemCadastrar = new JMenuItem("Cadastrar...");
        JMenuItem itemPesquisar = new JMenuItem("Pesquisar...");
        JMenuItem itemApagar   = new JMenuItem("Apagar...");
        JMenuItem itemSalvar   = new JMenuItem("Salvar");
        JMenuItem itemSair     = new JMenuItem("Sair");


        itemCadastrar.addActionListener(e -> abrirDialogoCadastro());
        itemPesquisar.addActionListener(e -> abrirDialogoPesquisa());
        itemApagar.addActionListener(e -> abrirDialogoApagar());
        itemSalvar.addActionListener(e -> salvarDados());
        itemSair.addActionListener(e -> System.exit(0));

        menuFuncionario.add(itemCadastrar);
        menuFuncionario.add(itemPesquisar);
        menuFuncionario.add(itemApagar);
        menuFuncionario.addSeparator();
        menuFuncionario.add(itemSalvar);
        menuFuncionario.addSeparator();
        menuFuncionario.add(itemSair);
        menuBar.add(menuFuncionario);
        setJMenuBar(menuBar);


        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        painelBotoes.setBackground(new Color(33, 87, 143));

        JButton btnCadastrar = criarBotao("➕ Cadastrar", new Color(52, 168, 83));
        JButton btnPesquisar = criarBotao("🔍 Pesquisar", new Color(66, 133, 244));
        JButton btnApagar    = criarBotao("🗑 Apagar",    new Color(220, 53, 69));
        JButton btnSalvar    = criarBotao("💾 Salvar",    new Color(255, 160, 0));
        JButton btnAtualizar = criarBotao("🔄 Listar Todos", new Color(108, 117, 125));


        btnCadastrar.addActionListener(e -> abrirDialogoCadastro());
        btnPesquisar.addActionListener(e -> abrirDialogoPesquisa());
        btnApagar.addActionListener(e -> abrirDialogoApagar());
        btnSalvar.addActionListener(e -> salvarDados());
        btnAtualizar.addActionListener(e -> atualizarTabela(controller.listarTodos()));

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnPesquisar);
        painelBotoes.add(btnApagar);
        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAtualizar);
        add(painelBotoes, BorderLayout.NORTH);


        String[] colunas = {"Matrícula", "Nome", "Cargo", "Salário (R$)"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabelaFuncionarios = new JTable(tableModel);
        tabelaFuncionarios.setRowHeight(28);
        tabelaFuncionarios.getTableHeader().setBackground(new Color(33, 87, 143));
        tabelaFuncionarios.getTableHeader().setForeground(Color.WHITE);
        tabelaFuncionarios.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(tabelaFuncionarios);
        add(scrollPane, BorderLayout.CENTER);


        statusLabel = new JLabel("  Sistema iniciado. Dados carregados do arquivo.");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);


        atualizarTabela(controller.listarTodos());

        setVisible(true);
    }


    private void abrirDialogoCadastro() {
        JTextField txtMatricula = new JTextField();
        JTextField txtNome      = new JTextField();
        JTextField txtCargo     = new JTextField();
        JTextField txtSalario   = new JTextField();

        Object[] campos = {
            "Matrícula:",  txtMatricula,
            "Nome:",       txtNome,
            "Cargo:",      txtCargo,
            "Salário (R$):", txtSalario
        };

        int opcao = JOptionPane.showConfirmDialog(
            this, campos, "Cadastrar Funcionário",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (opcao == JOptionPane.OK_OPTION) {
            String msg = controller.cadastrar(
                txtMatricula.getText(),
                txtNome.getText(),
                txtCargo.getText(),
                txtSalario.getText()
            );
            setStatus(msg);
            atualizarTabela(controller.listarTodos());
            JOptionPane.showMessageDialog(this, msg);
        }
    }

    private void abrirDialogoPesquisa() {
        String cargo = JOptionPane.showInputDialog(
            this, "Digite o cargo a pesquisar:", "Pesquisar por Cargo",
            JOptionPane.QUESTION_MESSAGE);

        if (cargo != null && !cargo.isBlank()) {
            Collection<Funcionario> resultado = controller.pesquisarPorCargo(cargo);
            if (resultado.isEmpty()) {
                setStatus("⚠️ Nenhum funcionário encontrado no cargo: " + cargo);
                JOptionPane.showMessageDialog(this,
                    "Nenhum funcionário encontrado no cargo: " + cargo, "Pesquisa",
                    JOptionPane.INFORMATION_MESSAGE);
            } else {
                atualizarTabela(resultado);
                setStatus("🔍 Resultado da pesquisa por cargo '" + cargo + "': " + resultado.size() + " encontrado(s).");
            }
        }
    }


    private void abrirDialogoApagar() {
        String matricula = JOptionPane.showInputDialog(
            this, "Digite a matrícula do funcionário a remover:", "Apagar Funcionário",
            JOptionPane.QUESTION_MESSAGE);

        if (matricula != null && !matricula.isBlank()) {
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Tem certeza que deseja remover o funcionário de matrícula '" + matricula + "'?",
                "Confirmar Remoção",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                String msg = controller.demitir(matricula);
                setStatus(msg);
                atualizarTabela(controller.listarTodos());
                JOptionPane.showMessageDialog(this, msg);
            }
        }
    }


    private void salvarDados() {
        String msg = controller.salvar();
        setStatus(msg);
        JOptionPane.showMessageDialog(this, msg);
    }

    private void atualizarTabela(Collection<Funcionario> funcionarios) {
        tableModel.setRowCount(0);
        for (Funcionario f : funcionarios) {
            tableModel.addRow(new Object[]{
                f.getMatricula(),
                f.getNome(),
                f.getCargo(),
                String.format("%.2f", f.getSalario())
            });
        }
    }

    private void setStatus(String mensagem) {
        statusLabel.setText("  " + mensagem);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        return btn;
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(FrontEnd::new);
    }
}
