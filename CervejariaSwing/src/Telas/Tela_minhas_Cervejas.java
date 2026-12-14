/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Telas;

import controller.CervejaController;
import java.util.LinkedList;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import model.Cerveja;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;

/**
 *
 * @author Franciele
 */
public class Tela_minhas_Cervejas extends javax.swing.JPanel {

    private LinkedList<Cerveja> listaCervejas = new LinkedList<>();

    /**
     * Creates new form Tela_minhas_Cerejas
     */
    public Tela_minhas_Cervejas() {
        initComponents();
        PlaceholderUtil.limparAoSelecionar(textoBusca, "Busque por tipo, avaliação ou data");
        setSize(900, 600);
        carregarTabela();
    }

    private void carregarTabela() {

        if (Tela_Principal.usuarioLogado == null) {
            return;
        }

        try {

            CervejaController controller = new CervejaController();

            listaCervejas = controller.listarMinhasCervejas(Tela_Principal.usuarioLogado.getId()
            );

            preencherTabela(listaCervejas);

            
            DefaultTableModel modelo = (DefaultTableModel) tabelaHistorico.getModel();

            modelo.setRowCount(0);

        } catch (RuntimeException e) {

            JOptionPane.showMessageDialog(null, "Erro ao carregar degustações: " + e.getMessage()
            );
        }
    }

    private void preencherTabela(LinkedList<Cerveja> cervejas) {

        DefaultTableModel modelo = new DefaultTableModel(new Object[][]{}, new String[]{
            "ID", "Nome", "Tipo", "Teor",
            "País de Origem", "Data", "Avaliação"
        }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Cerveja c : cervejas) {

            modelo.addRow(new Object[]{
                c.getId(),
                c.getNome(),
                c.getTipo(),
                c.getTeorAlcoolico(),
                c.getPais(),
                c.getData(),
                c.getAvaliacao()
            });
        }

        TabelaCervejas.setModel(modelo);

        TabelaCervejas.getColumnModel().getColumn(0).setMinWidth(0);
        TabelaCervejas.getColumnModel().getColumn(0).setMaxWidth(0);
        TabelaCervejas.getColumnModel().getColumn(0).setPreferredWidth(0);

        TableRowSorter<DefaultTableModel> ordenador = new TableRowSorter<>(modelo);

        TabelaCervejas.setRowSorter(ordenador);

        TabelaCervejas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        TabelaCervejas.setRowHeight(25);
    }

    private void buscarCerveja() {

        String busca = textoBusca.getText().trim().toLowerCase(Locale.ROOT);

        if (busca.isEmpty() || busca.equals("busque por tipo, avaliação ou data")) {

            preencherTabela(listaCervejas);
            return;
        }

        LinkedList<Cerveja> resultado = new LinkedList<>();

        for (Cerveja c : listaCervejas) {

            if (String.valueOf(c.getNome()).toLowerCase().contains(busca)
                    || String.valueOf(c.getTipo()).toLowerCase().contains(busca)
                    || String.valueOf(c.getTeorAlcoolico()).contains(busca)
                    || String.valueOf(c.getPais()).toLowerCase().contains(busca)
                    || String.valueOf(c.getAvaliacao()).contains(busca)
                    || String.valueOf(c.getData()).contains(busca)) {

                resultado.add(c);
            }
        }

        preencherTabela(resultado);

        if (resultado.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma degustação encontrada."
            );
        }
    }

    private void excluirCerveja() {

        Cerveja selecionada = obterCervejaSelecionada();

        if (selecionada == null) {
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(null, "Deseja excluir a degustação de " + selecionada.getNome() + "?", "Confirmar exclusão",
                JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {

            new CervejaController().remover(selecionada);

            JOptionPane.showMessageDialog(null, "Degustação excluída com sucesso!");

            carregarTabela();
        }
    }

    private Cerveja obterCervejaSelecionada() {

        int linha = TabelaCervejas.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(null, "Selecione uma cerveja na tabela.");

            return null;
        }

        linha = TabelaCervejas.convertRowIndexToModel(linha);

        int id = Integer.parseInt(TabelaCervejas.getModel().getValueAt(linha, 0).toString());

        Cerveja cerveja = new CervejaController().procurar(id);

        if (cerveja == null) {

            JOptionPane.showMessageDialog(
                    null, "Degustação não encontrada.");
        }

        return cerveja;
    }

    private void mostrarHistorico() {

        int linha = TabelaCervejas.getSelectedRow();

        DefaultTableModel modelo = (DefaultTableModel) tabelaHistorico.getModel();

        modelo.setRowCount(0);

        if (linha == -1) {
            return;
        }

        linha = TabelaCervejas.convertRowIndexToModel(linha);

        int id = Integer.parseInt(TabelaCervejas.getModel().getValueAt(linha, 0).toString());

        Cerveja selecionada = new CervejaController().procurar(id);

        if (selecionada == null) {
            return;
        }

        LinkedList<Cerveja> historico = new CervejaController().buscarHistorico(selecionada);

        for (Cerveja c : historico) {

            modelo.addRow(new Object[]{
                c.getData(),
                c.getAvaliacao(),
                c.getLocal(),
                c.getComentarios()
            });
        }

        tabelaHistorico.setRowHeight(25);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jFrame1 = new javax.swing.JFrame();
        jPanel1 = new javax.swing.JPanel();
        textoBusca = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        Buscar = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        TabelaCervejas = new javax.swing.JTable();
        btEditar = new javax.swing.JButton();
        btExcluir = new javax.swing.JButton();
        btVoltar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tabelaHistorico = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane3.setViewportView(jList1);

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setBackground(new java.awt.Color(23, 23, 23));
        setPreferredSize(new java.awt.Dimension(900, 600));

        jPanel1.setBackground(new java.awt.Color(23, 23, 23));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));

        textoBusca.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        textoBusca.setText("  Busque por tipo, avaliação ou data");
        textoBusca.setToolTipText("");
        textoBusca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(196, 122, 32)));
        textoBusca.setCaretColor(new java.awt.Color(245, 166, 35));
        textoBusca.setDisabledTextColor(new java.awt.Color(244, 235, 221));
        textoBusca.setPreferredSize(new java.awt.Dimension(330, 36));
        textoBusca.setSelectionColor(new java.awt.Color(196, 122, 32));
        textoBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                textoBuscaActionPerformed(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(23, 23, 23));
        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 32)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(244, 235, 221));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText(" Cervejas Degustadas");

        Buscar.setBackground(new java.awt.Color(245, 166, 35));
        Buscar.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        Buscar.setForeground(new java.awt.Color(23, 23, 23));
        Buscar.setText("Buscar");
        Buscar.setBorder(null);
        Buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BuscarActionPerformed(evt);
            }
        });

        TabelaCervejas.setBackground(new java.awt.Color(32, 37, 31));
        TabelaCervejas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        TabelaCervejas.setForeground(new java.awt.Color(255, 255, 255));
        TabelaCervejas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nome", "Tipo", "Teor", "Pais de Origem", "Data", "Avaliação"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TabelaCervejas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabelaCervejasMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(TabelaCervejas);

        btEditar.setText("Editar");
        btEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btEditarActionPerformed(evt);
            }
        });

        btExcluir.setText("Excluir");
        btExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btExcluirActionPerformed(evt);
            }
        });

        btVoltar.setText("Voltar");
        btVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btVoltarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(Buscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(textoBusca, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btEditar)
                        .addGap(43, 43, 43)
                        .addComponent(btExcluir)
                        .addGap(53, 53, 53)
                        .addComponent(btVoltar)))
                .addGap(153, 153, 153))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 556, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(textoBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btEditar)
                    .addComponent(btExcluir)
                    .addComponent(btVoltar))
                .addContainerGap(70, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(23, 23, 23));

        tabelaHistorico.setBackground(new java.awt.Color(32, 37, 31));
        tabelaHistorico.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        tabelaHistorico.setForeground(new java.awt.Color(255, 255, 255));
        tabelaHistorico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Data", "Avaliação", "Local", "Comentários"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(tabelaHistorico);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(54, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btExcluirActionPerformed
        excluirCerveja();        // TODO add your handling code here:
    }//GEN-LAST:event_btExcluirActionPerformed

    private void btEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btEditarActionPerformed
        Cerveja selecionada = obterCervejaSelecionada();

        if (selecionada != null) {
            Tela_Principal.frame.trocarTela(new EditarCerveja(selecionada));
        }        // TODO add your handling code here:
    }//GEN-LAST:event_btEditarActionPerformed

    private void TabelaCervejasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabelaCervejasMouseClicked
        mostrarHistorico();
        // TODO add your handling code here:
    }//GEN-LAST:event_TabelaCervejasMouseClicked

    private void BuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BuscarActionPerformed
        buscarCerveja();    // TODO add your handling code here:
    }//GEN-LAST:event_BuscarActionPerformed

    private void textoBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textoBuscaActionPerformed

    }//GEN-LAST:event_textoBuscaActionPerformed

    private void btVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btVoltarActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_princ());         // TODO add your handling code here:
    }//GEN-LAST:event_btVoltarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Buscar;
    private javax.swing.JTable TabelaCervejas;
    private javax.swing.JButton btEditar;
    private javax.swing.JButton btExcluir;
    private javax.swing.JButton btVoltar;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JList<String> jList1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tabelaHistorico;
    private javax.swing.JTextField textoBusca;
    // End of variables declaration//GEN-END:variables
}
