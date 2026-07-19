package masterline_ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.table.DefaultTableModel;
import masterline.Calculadora;
import masterline.Cliente;
import masterline.Painel;
import masterline.ClienteDAO;
import masterline.ConexaoBanco;
import masterline.PainelDAO;

/**
 *
 * @author mint
 */
public class TelaConsulta extends javax.swing.JPanel {

    /**
     * Creates new form TelaConsulta
     */
    private List<Cliente> clientesFiltro = new ArrayList<>();
    private List<Painel> paineisExibidos = new ArrayList<>();
    private final ClienteDAO clienteDAO = new ClienteDAO(new ConexaoBanco());
    private final PainelDAO painelDAO = new PainelDAO(new ConexaoBanco());
    private masterline_ui.TelaPrincipal telaPrincipalRef;

    public void setTelaPrincipalRef(masterline_ui.TelaPrincipal ref) {
        this.telaPrincipalRef = ref;
    }

    public TelaConsulta() {
        initComponents();
        estabilizarTabelaPaineis();
        configurarComboClienteFiltro();
        carregarTabelaPaineis(null);
    }

    private void configurarComboClienteFiltro() {
        atualizarComboClienteFiltro();
        cbClienteFiltro.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                atualizarComboClienteFiltro();
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
            }
        });
    }

    private void atualizarComboClienteFiltro() {
        Object selecionadoAntes = cbClienteFiltro.getSelectedItem();
        clientesFiltro = clienteDAO.buscarTodos();

        DefaultComboBoxModel<String> modelo = new DefaultComboBoxModel<>();
        modelo.addElement("Todos");
        for (Cliente c : clientesFiltro) {
            modelo.addElement(c.getNome() + " - " + c.getCidade());
        }
        cbClienteFiltro.setModel(modelo);

        if (selecionadoAntes != null) {
            cbClienteFiltro.setSelectedItem(selecionadoAntes);
        }
    }

    private Cliente getClienteFiltroSelecionado() {
        int index = cbClienteFiltro.getSelectedIndex();
        if (index <= 0) {
            return null;
        }
        return clientesFiltro.get(index - 1);
    }

    private void carregarTabelaPaineis(Cliente filtro) {
        DefaultTableModel modelo = (DefaultTableModel) tabelaPaineis.getModel();
        modelo.setRowCount(0);

        paineisExibidos = (filtro == null)
                ? painelDAO.buscarTodos()
                : painelDAO.buscarPorCliente(filtro.getId());

        for (Painel p : paineisExibidos) {
            Cliente c = clienteDAO.buscarPorId(p.getIdCliente());
            String nomeCliente = (c != null) ? c.getNome() : "Desconhecido";

            double potenciaTotal = Calculadora.calcularPotenciaTotal(
                    p.getPotResfriados(), p.getPotCongelados(), p.getPotCasaMaquinas());
            double correnteTotal = Calculadora.calcularCorrente(potenciaTotal, p.getTensao());
            String disjuntorGeral = Calculadora.recomendarDisjuntor(correnteTotal);
            String distribuicao = Calculadora.recomendarDistribuicao(correnteTotal);

            modelo.addRow(new Object[]{
                nomeCliente,
                p.getNome(),
                p.getTensao() + " V",
                String.format("%.2f A", correnteTotal),
                disjuntorGeral,
                distribuicao
            });
        }
    }

    private void estabilizarTabelaPaineis() {
        tabelaPaineis.getTableHeader().setBackground(new Color(0x1C, 0x1F, 0x23));
        tabelaPaineis.getTableHeader().setForeground(Color.WHITE);
        tabelaPaineis.getTableHeader().setFont(tabelaPaineis.getTableHeader().getFont().deriveFont(Font.BOLD));
        tabelaPaineis.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(0x41, 0x44, 0x47)));

        tabelaPaineis.setBackground(new Color(0x20, 0x24, 0x27));
        tabelaPaineis.setForeground(Color.WHITE);
        tabelaPaineis.setGridColor(new Color(0x41, 0x44, 0x47));
        tabelaPaineis.setSelectionBackground(new Color(0x12, 0x58, 0xA9));
        tabelaPaineis.setSelectionForeground(Color.WHITE);
        tabelaPaineis.setRowHeight(28);
        tabelaPaineis.setShowGrid(true);
        tabelaPaineis.setIntercellSpacing(new Dimension(1, 1));
        tabelaPaineis.setFillsViewportHeight(true);

        scrollListaPaineis.getViewport().setBackground(new Color(0x20, 0x24, 0x27));
        scrollListaPaineis.setBorder(BorderFactory.createLineBorder(new Color(0x41, 0x44, 0x47)));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        painelFiltroPainel = new javax.swing.JPanel();
        lblClienteFiltro = new javax.swing.JLabel();
        cbClienteFiltro = new javax.swing.JComboBox<>();
        btnPesquisarPainel = new javax.swing.JButton();
        painelListaPaineis = new javax.swing.JPanel();
        lblTituloListaPaineis = new javax.swing.JLabel();
        scrollListaPaineis = new javax.swing.JScrollPane();
        tabelaPaineis = new javax.swing.JTable();
        painelAcoesPaineis = new javax.swing.JPanel();
        btnEditarPainel = new javax.swing.JButton();
        btnDetalhesPainel = new javax.swing.JButton();
        btnExcluirPainel = new javax.swing.JButton();

        setBackground(new java.awt.Color(32, 36, 39));
        setLayout(new java.awt.BorderLayout());

        painelFiltroPainel.setBackground(new java.awt.Color(32, 36, 39));
        painelFiltroPainel.setLayout(new java.awt.GridBagLayout());

        lblClienteFiltro.setBackground(new java.awt.Color(33, 36, 39));
        lblClienteFiltro.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        lblClienteFiltro.setForeground(new java.awt.Color(255, 255, 255));
        lblClienteFiltro.setText("Cliente:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 5);
        painelFiltroPainel.add(lblClienteFiltro, gridBagConstraints);

        cbClienteFiltro.setBackground(new java.awt.Color(48, 51, 54));
        cbClienteFiltro.setFont(new java.awt.Font("Inter", 0, 14)); // NOI18N
        cbClienteFiltro.setForeground(new java.awt.Color(255, 255, 255));
        cbClienteFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 5);
        painelFiltroPainel.add(cbClienteFiltro, gridBagConstraints);

        btnPesquisarPainel.setBackground(new java.awt.Color(48, 51, 54));
        btnPesquisarPainel.setForeground(new java.awt.Color(255, 255, 255));
        btnPesquisarPainel.setText("Pesquisar");
        btnPesquisarPainel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPesquisarPainel.addActionListener(this::btnPesquisarPainelActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 10, 5, 5);
        painelFiltroPainel.add(btnPesquisarPainel, gridBagConstraints);

        add(painelFiltroPainel, java.awt.BorderLayout.PAGE_START);

        painelListaPaineis.setBackground(new java.awt.Color(32, 36, 39));
        painelListaPaineis.setLayout(new java.awt.BorderLayout());

        lblTituloListaPaineis.setBackground(new java.awt.Color(48, 51, 54));
        lblTituloListaPaineis.setFont(new java.awt.Font("Inter", 1, 16)); // NOI18N
        lblTituloListaPaineis.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloListaPaineis.setText("LISTA DE PAINÉIS");
        painelListaPaineis.add(lblTituloListaPaineis, java.awt.BorderLayout.PAGE_START);

        tabelaPaineis.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cliente", "Painel", "Tensão", "Corrente Total", "Disjuntor Geral", "Distribuição"
            }
        ));
        scrollListaPaineis.setViewportView(tabelaPaineis);

        painelListaPaineis.add(scrollListaPaineis, java.awt.BorderLayout.CENTER);

        painelAcoesPaineis.setBackground(new java.awt.Color(33, 36, 39));
        painelAcoesPaineis.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 40, 15));

        btnEditarPainel.setBackground(new java.awt.Color(48, 51, 54));
        btnEditarPainel.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarPainel.setText("Editar");
        btnEditarPainel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEditarPainel.addActionListener(this::btnEditarPainelActionPerformed);
        painelAcoesPaineis.add(btnEditarPainel);

        btnDetalhesPainel.setBackground(new java.awt.Color(48, 51, 54));
        btnDetalhesPainel.setForeground(new java.awt.Color(255, 255, 255));
        btnDetalhesPainel.setText("Ver Detalhes");
        btnDetalhesPainel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDetalhesPainel.addActionListener(this::btnDetalhesPainelActionPerformed);
        painelAcoesPaineis.add(btnDetalhesPainel);

        btnExcluirPainel.setBackground(new java.awt.Color(48, 51, 54));
        btnExcluirPainel.setForeground(new java.awt.Color(255, 255, 255));
        btnExcluirPainel.setText("Excluir");
        btnExcluirPainel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExcluirPainel.addActionListener(this::btnExcluirPainelActionPerformed);
        painelAcoesPaineis.add(btnExcluirPainel);

        painelListaPaineis.add(painelAcoesPaineis, java.awt.BorderLayout.PAGE_END);

        add(painelListaPaineis, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPesquisarPainelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarPainelActionPerformed
        carregarTabelaPaineis(getClienteFiltroSelecionado());
        if (paineisExibidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum painel encontrado para o filtro selecionado.", "Sem resultados", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnPesquisarPainelActionPerformed

    private void btnEditarPainelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarPainelActionPerformed
        int linha = tabelaPaineis.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um painel na tabela para editar.", "Nenhum painel selecionado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Painel p = paineisExibidos.get(linha);
        if (telaPrincipalRef != null) {
            telaPrincipalRef.abrirPainelParaEdicao(p);
        } else {
            JOptionPane.showMessageDialog(this, "Não foi possível abrir a edição.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnEditarPainelActionPerformed

    private void btnDetalhesPainelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetalhesPainelActionPerformed
        int linha = tabelaPaineis.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um painel na tabela.", "Nenhum painel selecionado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Painel p = paineisExibidos.get(linha);
        Cliente c = clienteDAO.buscarPorId(p.getIdCliente());

        double potenciaTotal = Calculadora.calcularPotenciaTotal(p.getPotResfriados(), p.getPotCongelados(), p.getPotCasaMaquinas());
        double correnteTotal = Calculadora.calcularCorrente(potenciaTotal, p.getTensao());
        String disjuntorGeral = Calculadora.recomendarDisjuntor(correnteTotal);
        String distribuicao = Calculadora.recomendarDistribuicao(correnteTotal);
        int totalC10 = Calculadora.calcularTotalC10(p.getQtdPontosResfriados(), p.getTensao());
        int totalIDR = Calculadora.calcularIDR(p.getQtdPontosResfriados());
        double correntePorCamara = p.getQtdCamarasCongelados() > 0
                ? Calculadora.calcularCorrenteCamara(p.getPotCongelados(), p.getQtdCamarasCongelados(), p.getTensao())
                : 0.0;

        String mensagem = "Cliente: " + (c != null ? c.getNome() : "Desconhecido") + "\n"
                + "Painel: " + p.getNome() + "\n"
                + "Nº Série: PNL-" + String.format("%04d", p.getId()) + "\n"
                + "Tensão: " + p.getTensao() + " V\n\n"
                + "Corrente Total: " + String.format("%.2f A", correnteTotal) + "\n"
                + "Disjuntor Geral: " + disjuntorGeral + "\n"
                + "Distribuição: " + distribuicao + "\n"
                + "Total C10: " + totalC10 + "\n"
                + "Total IDR: " + totalIDR + "\n"
                + "Corrente por Câmara: " + String.format("%.2f A", correntePorCamara) + "\n\n"
                + "Resfriados: " + p.getQtdPontosResfriados() + " pontos, " + String.format("%.0f", p.getPotResfriados()) + " W\n"
                + "Congelados: " + p.getQtdCamarasCongelados() + " câmaras, " + String.format("%.0f", p.getPotCongelados()) + " W\n"
                + "Casa de Máquinas: " + String.format("%.0f", p.getPotCasaMaquinas()) + " W\n"
                + "Controlador: " + p.getTipoControlador() + (p.isUsaXweb() ? " (XWEB)" : "")
                + (p.getObservacoes() != null && !p.getObservacoes().isEmpty() ? "\n\nObservações: " + p.getObservacoes() : "");

        JOptionPane.showMessageDialog(this, mensagem, "Detalhes do Painel", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnDetalhesPainelActionPerformed

    private void btnExcluirPainelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirPainelActionPerformed
        int linha = tabelaPaineis.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um painel na tabela para excluir.", "Nenhum painel selecionado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Painel p = paineisExibidos.get(linha);
        int confirmacao = JOptionPane.showConfirmDialog(this,
                "Deseja realmente excluir o painel \"" + p.getNome() + "\"?", "Confirmar exclusão", JOptionPane.YES_NO_OPTION);
        if (confirmacao == JOptionPane.YES_OPTION) {
            painelDAO.excluir(p.getId());
            carregarTabelaPaineis(getClienteFiltroSelecionado());
        }
    }//GEN-LAST:event_btnExcluirPainelActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDetalhesPainel;
    private javax.swing.JButton btnEditarPainel;
    private javax.swing.JButton btnExcluirPainel;
    private javax.swing.JButton btnPesquisarPainel;
    private javax.swing.JComboBox<String> cbClienteFiltro;
    private javax.swing.JLabel lblClienteFiltro;
    private javax.swing.JLabel lblTituloListaPaineis;
    private javax.swing.JPanel painelAcoesPaineis;
    private javax.swing.JPanel painelFiltroPainel;
    private javax.swing.JPanel painelListaPaineis;
    private javax.swing.JScrollPane scrollListaPaineis;
    private javax.swing.JTable tabelaPaineis;
    // End of variables declaration//GEN-END:variables
}
