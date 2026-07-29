package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import controller.BibliotecaController;

public class TelaBiblioteca extends JFrame {
	
	private static final long serialVersionUID = 1L;

    // 1. Atributos - Todos os 8 campos do mockup
    public JTextField txtId, txtTitulo, txtAutor, txtGenero, txtIdioma, txtQuantidade, 
                      txtPreco;
    
    public JButton btnSelecionar, btnAtualizar, btnExcluir, btnInserir;
    public JTable tabela;
    public DefaultTableModel modeloTabela;
    private BibliotecaController Controller;

    public TelaBiblioteca() {
        setTitle("Gerenciamento de Clientes - Sistema Corporativo");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        

        // --- PAINEL NORTE: FORMULÁRIO ---
        JPanel painelFormulario = new JPanel();
        painelFormulario.setLayout(new BoxLayout(painelFormulario, BoxLayout.Y_AXIS));
        painelFormulario.setBorder(BorderFactory.createTitledBorder("Dados da Biblioteca"));

        // Linha 1: ID, livro,titulo
        JPanel linha1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtId = new JTextField(5); txtId.setEditable(false);
        txtTitulo = new JTextField(10);
        linha1.add(new JLabel("ID:")); linha1.add(txtId);
        linha1.add(new JLabel("Titulo")); linha1.add(txtTitulo);

        // Linha 2: Autor, Genero
        JPanel linha2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtAutor = new JTextField(12);
        txtGenero = new JTextField(12);
        linha2.add(new JLabel("Autor:")); linha2.add(txtAutor);
        linha2.add(new JLabel("Genero:")); linha2.add(txtGenero);

        // Linha 3: Idioma, Quantidade, preço
        JPanel linha3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtIdioma = new JTextField(8);
        txtQuantidade = new JTextField(25);
        txtPreco = new JTextField(5);
        linha3.add(new JLabel("Idioma:")); linha3.add(txtIdioma);
        linha3.add(new JLabel("Quantidade:")); linha3.add(txtQuantidade);
        linha3.add(new JLabel("Preço:")); linha3.add(txtPreco);

        

        // Adiciona todas as linhas ao painel de formulário
        painelFormulario.add(linha1);
        painelFormulario.add(linha2);
        painelFormulario.add(linha3);

        // --- PAINEL CENTRAL: BOTÕES E TABELA ---
        JPanel painelCentral = new JPanel(new BorderLayout());
        
        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnInserir = new JButton("Inserir");
        btnSelecionar = new JButton("Selecionar");
        btnAtualizar = new JButton("Atualizar");
        btnExcluir = new JButton("Excluir");
        
        painelBotoes.add(btnInserir);
        painelBotoes.add(btnSelecionar);
        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnExcluir);
        

        // Tabela
        String[] colunas = {"ID", "Titulo", "Autor", "Gênero", "Idioma", "Quantidade", "Preço"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modeloTabela);
        JScrollPane scrollTabela = new JScrollPane(tabela);

        painelCentral.add(painelBotoes, BorderLayout.NORTH);
        painelCentral.add(scrollTabela, BorderLayout.CENTER);

        // Adiciona os painéis principais ao frame
        add(painelFormulario, BorderLayout.NORTH);
        add(painelCentral, BorderLayout.CENTER);

     // Inicializa o controller
        this.Controller = new BibliotecaController(this);
    }
}
