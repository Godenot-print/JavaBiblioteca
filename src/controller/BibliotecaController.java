package controller;

import dao.BibliotecaDAO;
import model.Livro;
import view.TelaBiblioteca;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BibliotecaController {

    private TelaBiblioteca tela;
    private BibliotecaDAO dao;

    public BibliotecaController(TelaBiblioteca tela) {
        this.tela = tela;
        this.dao = new BibliotecaDAO();
        initController();
    }

    private void initController() {
        // Configura as ações dos botões
    	tela.btnInserir.addActionListener(e -> inserirLivro());
        tela.btnSelecionar.addActionListener(e -> selecionarLivro());
        tela.btnAtualizar.addActionListener(e -> atualizarLivro());
        tela.btnExcluir.addActionListener(e -> excluirLivro());

        // Ação ao clicar na tabela (Preenche os 7 campos automaticamente)
        tela.tabela.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tela.tabela.getSelectedRow() != -1) {
                selecionarLivro();
            }
        });

        carregarTabela(); // Já inicia a tela com os dados do banco
    }

    private void inserirLivro() {
        Livro c = new Livro();
        
        // Se o campo ID não estiver vazio, é uma atualização
        if (!tela.txtId.getText().isEmpty()) {
            c.setId(Integer.parseInt(tela.txtId.getText()));
        }

        // Lendo os campos da tela
        c.setTitulo(tela.txtTitulo.getText());
        c.setAutor(tela.txtAutor.getText());
        c.setGenero(tela.txtGenero.getText());
        c.setIdioma(tela.txtIdioma.getText());
        c.setQuantidade(Integer.parseInt(tela.txtQuantidade.getText()));
        c.setPreco(tela.txtPreco.getText());
        

        if (c.getId() == 0) {
            dao.atualizar(c);
            JOptionPane.showMessageDialog(tela, "Livro inserido com sucesso!");
        }

        excluirCampos();
        carregarTabela();
    }

    private void atualizarLivro() {
    	 if (tela.txtId.getText().isEmpty()) {
    	        JOptionPane.showMessageDialog(
    	            tela,
    	            "Selecione um livro antes de atualizar."
    	        );
    	        return;
    	    }

    	    if (tela.txtQuantidade.getText().isEmpty()) {
    	        JOptionPane.showMessageDialog(
    	            tela,
    	            "Informe a quantidade do livro."
    	        );
    	        return;
    	    }

    	    Livro c = new Livro();

    	    // Pega o ID do livro selecionado
    	    c.setId(Integer.parseInt(tela.txtId.getText()));

    	    // Pega os dados dos campos
    	    c.setTitulo(tela.txtTitulo.getText());
    	    c.setAutor(tela.txtAutor.getText());
    	    c.setGenero(tela.txtGenero.getText());
    	    c.setIdioma(tela.txtIdioma.getText());
    	    c.setQuantidade(Integer.parseInt(tela.txtQuantidade.getText()));
    	    c.setPreco(tela.txtPreco.getText());

    	    // Atualiza o livro
    	    dao.atualizar(c);

    	    JOptionPane.showMessageDialog(
    	        tela,
    	        "Livro atualizado com sucesso!"
    	    );

    	    excluirCampos();
    	    carregarTabela();
    }
    
    public void carregarTabela() {
        DefaultTableModel modelo = (DefaultTableModel) tela.tabela.getModel();
        modelo.setNumRows(0); // Limpa a tabela antes de carregar
        List<Livro> lista = dao.inserir();

        for (Livro c : lista) {
            modelo.addRow(new Object[]{
                c.getId(),
                c.getTitulo(),
                c.getAutor(),
                c.getGenero(),
                c.getIdioma(),
                c.getQuantidade(),
                c.getPreco()
            });
        }
    }

    private void selecionarLivro() {
        int linha = tela.tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(
                tela,
                "Selecione um livro na tabela."
            );
            return;
        }

        int id = (int) tela.tabela.getValueAt(linha, 0);

        Livro c = dao.buscarPorId(id);

        tela.txtId.setText(String.valueOf(c.getId()));
        tela.txtTitulo.setText(c.getTitulo());
        tela.txtAutor.setText(c.getAutor());
        tela.txtGenero.setText(c.getGenero());
        tela.txtIdioma.setText(c.getIdioma());
        tela.txtQuantidade.setText(String.valueOf(c.getQuantidade()));
        tela.txtPreco.setText(String.valueOf(c.getPreco()));
    }
        

    private void excluirCampos() {
        tela.txtId.setText("");
        tela.txtTitulo.setText("");
        tela.txtAutor.setText("");
        tela.txtGenero.setText("");
        tela.txtIdioma.setText("");
        tela.txtQuantidade.setText("");
        tela.txtPreco.setText("");
        
    }

    private void excluirLivro() {
        if (!tela.txtId.getText().isEmpty()) {
            int id = Integer.parseInt(tela.txtId.getText());
            dao.excluir(id);
            JOptionPane.showMessageDialog(tela, "Excluído com sucesso!");
            excluirCampos();
            carregarTabela();
        }
    }
}
