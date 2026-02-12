package app;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Calendar;
import java.util.List;
import model.Cliente;
import model.Produto;
import model.Venda;
import model.VendaAnimal;
import model.VendaVegetal;
import util.ArquivoUtil;

public class Main {
    private static final String ARQUIVO_PRODUTOS = "produtos.dat";
    private static final String ARQUIVO_CLIENTES = "clientes.dat";
    private static final String ARQUIVO_VENDAS = "vendas.dat";
    private static List<Produto> produtos;
    private static List<Cliente> clientes;
    private static List<Venda> vendas;

    public static void main(String[] args) {
        produtos = ArquivoUtil.carregarDados(ARQUIVO_PRODUTOS);
        clientes = ArquivoUtil.carregarDados(ARQUIVO_CLIENTES);
        vendas = ArquivoUtil.carregarDados(ARQUIVO_VENDAS);
        
        SwingUtilities.invokeLater(Main::criarGUI);
    }

    private static void criarGUI() {
        JFrame frame = new JFrame("Vendas do Paulo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLayout(new BorderLayout());

        // tela principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(240, 240, 240));

        // título
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitulo.setBackground(new Color(34, 139, 34)); 
        JLabel titulo = new JLabel("Vendas do Paulo");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 30));
        panelTitulo.add(titulo);

        // tela de cadastro
        JPanel panelCadastro = new JPanel(new GridLayout(8, 2, 10, 10));
        panelCadastro.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(34, 139, 34), 2), "Cadastro", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 16), new Color(34, 139, 34)));
        panelCadastro.setBackground(Color.WHITE);

        JTextField nomeCliente = new JTextField();
        JTextField cpfCliente = new JTextField();
        JTextField telefoneCliente = new JTextField();
        JTextField nomeProduto = new JTextField();
        JComboBox<String> origemProduto = new JComboBox<>(new String[]{"Animal", "Vegetal"});
        JTextField custoProducao = new JTextField();
        JButton btnCadastrar = new JButton("Cadastrar");

        btnCadastrar.setBackground(new Color(34, 139, 34));
        btnCadastrar.setForeground(Color.WHITE);
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCadastrar.setFocusPainted(false);
        btnCadastrar.setBorderPainted(false);
        btnCadastrar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnCadastrar.setPreferredSize(new Dimension(150, 40));

        panelCadastro.add(new JLabel("Nome do Cliente"));
        panelCadastro.add(nomeCliente);
        panelCadastro.add(new JLabel("CPF"));
        panelCadastro.add(cpfCliente);
        panelCadastro.add(new JLabel("Telefone"));
        panelCadastro.add(telefoneCliente);
        panelCadastro.add(new JLabel("Nome do Produto"));
        panelCadastro.add(nomeProduto);
        panelCadastro.add(new JLabel("Origem"));
        panelCadastro.add(origemProduto);
        panelCadastro.add(new JLabel("Custo de Produção R$"));
        panelCadastro.add(custoProducao);
        panelCadastro.add(new JLabel(""));
        panelCadastro.add(btnCadastrar);

        // tela de exibição
        JPanel panelExibir = new JPanel(new FlowLayout());
        panelExibir.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(34, 139, 34), 2), "Exibir Relatórios", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 16), new Color(34, 139, 34)));
        panelExibir.setBackground(Color.WHITE);

        // combobox do mês
        String[] meses = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };
        JComboBox<String> comboMeses = new JComboBox<>(meses);
        comboMeses.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboMeses.setPreferredSize(new Dimension(150, 30));
        
        // botão do relatório
        JButton btnRelatorio = new JButton("Relatório");
        btnRelatorio.setBackground(new Color(34, 139, 34));
        btnRelatorio.setForeground(Color.WHITE);
        btnRelatorio.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRelatorio.setPreferredSize(new Dimension(150, 40));
        
        // botão das vendas do mês
        JButton btnVendasMes = new JButton("Vendas do Mês");
        btnVendasMes.setBackground(new Color(34, 139, 34));
        btnVendasMes.setForeground(Color.WHITE);
        btnVendasMes.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVendasMes.setPreferredSize(new Dimension(150, 40));
        
        // botão do total de vendas
        JButton btnVendasTotais = new JButton("Vendas Totais");
        btnVendasTotais.setBackground(new Color(34, 139, 34));
        btnVendasTotais.setForeground(Color.WHITE);
        btnVendasTotais.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVendasTotais.setPreferredSize(new Dimension(150, 40));

        // adicionando combobox na tela
        panelExibir.add(new JLabel("Selecione o Mês:"));
        panelExibir.add(comboMeses);
        panelExibir.add(btnRelatorio);
        panelExibir.add(btnVendasMes);
        panelExibir.add(btnVendasTotais);

        panelPrincipal.add(panelCadastro, BorderLayout.CENTER);
        panelPrincipal.add(panelExibir, BorderLayout.SOUTH);
        frame.add(panelTitulo, BorderLayout.NORTH);
        frame.add(panelPrincipal, BorderLayout.CENTER);

        // botão de cadastro
        btnCadastrar.addActionListener(e -> {
            String nomeC = nomeCliente.getText().trim();
            String cpfC = cpfCliente.getText().trim();
            String telefoneC = telefoneCliente.getText().trim();
            String nomeP = nomeProduto.getText().trim();
            String origemP = (String) origemProduto.getSelectedItem();

            if (nomeC.isEmpty() || cpfC.isEmpty() || telefoneC.isEmpty() || nomeP.isEmpty() || custoProducao.getText().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Todos os campos devem ser preenchidos.");
                return;
            }

            if (!validarCPF(cpfC)) {
                JOptionPane.showMessageDialog(frame, "CPF inválido. Certifique-se de inserir um CPF válido com 11 dígitos.");
                return;
            }

            if (!validarTelefone(telefoneC)) {
                JOptionPane.showMessageDialog(frame, "Telefone inválido. Insira um número de telefone válido.");
                return;
            }

            try {
                double custo = Double.parseDouble(custoProducao.getText().replace(",", "."));
                Cliente cliente = new Cliente(nomeC, telefoneC, cpfC);
                clientes.add(cliente);

                Produto produto = new Produto(nomeP, origemP, custo, custo, Calendar.getInstance());
                produtos.add(produto);

                if ("Animal".equals(origemP)) {
                    // cria a venda animal
                    VendaAnimal vendaAnimal = new VendaAnimal(cliente, custo, Calendar.getInstance(), produto);

                    // calcula o aumento e o valor final
                    double aumento = vendaAnimal.calcularValorFinal() - custo; // o aumento = valor final - custo original
                    double precoFinal = vendaAnimal.calcularValorFinal();

                    // mensagem do aumento e preço final
                    int resposta = JOptionPane.showConfirmDialog(frame, 
                            "O aumento no preço será de R$ " + String.format("%.2f", aumento) + 
                            ". O preço final será R$ " + String.format("%.2f", precoFinal) + 
                            ". Deseja continuar com o cadastro?", 
                            "Confirmar Aumento", 
                            JOptionPane.YES_NO_OPTION);

                    if (resposta == JOptionPane.YES_OPTION) {
                        vendas.add(vendaAnimal);
                        ArquivoUtil.salvarDados(produtos, ARQUIVO_PRODUTOS);
                        ArquivoUtil.salvarDados(clientes, ARQUIVO_CLIENTES);
                        ArquivoUtil.salvarDados(vendas, ARQUIVO_VENDAS);
                        JOptionPane.showMessageDialog(frame, "Cadastro realizado com sucesso!");
                    }
                } else {
                    VendaVegetal vendaVegetal = new VendaVegetal(cliente, custo, Calendar.getInstance(), produto);
                    vendas.add(vendaVegetal);
                    ArquivoUtil.salvarDados(produtos, ARQUIVO_PRODUTOS);
                    ArquivoUtil.salvarDados(clientes, ARQUIVO_CLIENTES);
                    ArquivoUtil.salvarDados(vendas, ARQUIVO_VENDAS);
                    JOptionPane.showMessageDialog(frame, "Cadastro realizado com sucesso!");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Insira um valor numérico válido para o custo de produção.");
            }
        });

        // ação do botão do relatório
        btnRelatorio.addActionListener(e -> exibirRelatorio());

        // ação do botão de vendas do mês
        btnVendasMes.addActionListener(e -> {
            // obtenção do mês selecionado no combobox
            int mesSelecionado = comboMeses.getSelectedIndex(); // começa em 0 -> janeiro
            exibirVendasDoMes(mesSelecionado);
        });

        // ação do botão do total de vendas
        btnVendasTotais.addActionListener(e -> exibirVendasTotais());

        frame.setVisible(true);
    }

    private static void exibirRelatorio() {
        double valorTotal = 0.0;
        StringBuilder relatorio = new StringBuilder("Relatório de Vendas:\n");
        for (Venda venda : vendas) {
            relatorio.append("Cliente: ").append(venda.getCliente().getNome())
                    .append(", Produto: ").append(venda.getProduto().getNome())
                    .append(", Valor Final: R$ ").append(String.format("%.2f", venda.calcularValorFinal()))
                    .append(", Data: ").append(venda.getDataHorario().getTime())
                    .append("\n");

            valorTotal += venda.calcularValorFinal();
        }
        relatorio.append("\nValor Total: R$ ").append(String.format("%.2f", valorTotal));
        JOptionPane.showMessageDialog(null, relatorio.toString());
    }

    private static void exibirVendasDoMes(int mesSelecionado) {
        double valorTotal = 0.0;
        StringBuilder relatorioMes = new StringBuilder("Vendas do Mês (" + obterNomeMes(mesSelecionado) + "):\n");
        Calendar inicioMes = Calendar.getInstance();
        inicioMes.set(Calendar.MONTH, mesSelecionado); // definição do mês
        inicioMes.set(Calendar.DAY_OF_MONTH, 1); // começo do mês

        Calendar fimMes = Calendar.getInstance();
        fimMes.set(Calendar.MONTH, mesSelecionado); // definição do mês
        fimMes.set(Calendar.DAY_OF_MONTH, fimMes.getActualMaximum(Calendar.DAY_OF_MONTH)); // último dia do mês

        for (Venda venda : vendas) {
            if (!venda.getDataHorario().before(inicioMes) && !venda.getDataHorario().after(fimMes)) {
                relatorioMes.append("Cliente: ").append(venda.getCliente().getNome())
                        .append(", Produto: ").append(venda.getProduto().getNome())
                        .append(", Valor Final: R$ ").append(String.format("%.2f", venda.calcularValorFinal()))
                        .append("\n");

                valorTotal += venda.calcularValorFinal();
            }
        }

        relatorioMes.append("\nValor Total no Mês: R$ ").append(String.format("%.2f", valorTotal));
        JOptionPane.showMessageDialog(null, relatorioMes.toString());
    }

    private static void exibirVendasTotais() {
        double valorTotal = 0.0;
        StringBuilder relatorioTotal = new StringBuilder("Vendas Totais:\n");
        for (Venda venda : vendas) {
            relatorioTotal.append("Cliente: ").append(venda.getCliente().getNome())
                    .append(", Produto: ").append(venda.getProduto().getNome())
                    .append(", Valor Final: R$ ").append(String.format("%.2f", venda.calcularValorFinal()))
                    .append("\n");

            valorTotal += venda.calcularValorFinal();
        }
        relatorioTotal.append("\nValor Total: R$ ").append(String.format("%.2f", valorTotal));
        JOptionPane.showMessageDialog(null, relatorioTotal.toString());
    }

    private static boolean validarCPF(String cpf) {
        return cpf.matches("\\d{11}");
    }

    private static boolean validarTelefone(String telefone) {
        return telefone.matches("\\d{10}|\\d{11}");
    }

    private static String obterNomeMes(int mes) {
        String[] meses = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };
        return meses[mes];
    }
}
