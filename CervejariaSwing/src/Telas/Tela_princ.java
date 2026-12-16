/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Telas;

import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;

/**
 *
 * @author Franciele
 */
public class Tela_princ extends javax.swing.JPanel {

    /**
     * Creates new form Tela_princ
     */
    public Tela_princ() {
        initComponents();

        //Cadastrar Cerveja
        try {
            URL caminho = getClass().getResource("/imagens/cerveja_caneca.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Cadastrar_Cerveja.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Cadastrar_Cerveja.setPreferredSize(new Dimension(150, 90));

            Cadastrar_Cerveja.setText(
                    "<html><center>Cadastrar<br>Cerveja</center></html>"
            );

            Cadastrar_Cerveja.setHorizontalTextPosition(SwingConstants.CENTER);
            Cadastrar_Cerveja.setVerticalTextPosition(SwingConstants.BOTTOM);
            Cadastrar_Cerveja.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

        //Minhas cervejas
        try {
            URL caminho = getClass().getResource("/imagens/lista.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Minhas_Cervejas.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Minhas_Cervejas.setPreferredSize(new Dimension(150, 90));

            Minhas_Cervejas.setText(
                    "<html><center>Minhas<br>Cervejas</center></html>"
            );

            Minhas_Cervejas.setHorizontalTextPosition(SwingConstants.CENTER);
            Minhas_Cervejas.setVerticalTextPosition(SwingConstants.BOTTOM);
            Minhas_Cervejas.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

        //Galeria
        try {
            URL caminho = getClass().getResource("/imagens/galeria.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Galeria_Geral.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Galeria_Geral.setPreferredSize(new Dimension(150, 90));

            Galeria_Geral.setText(
                    "<html><center>Galeria<br>Geral</center></html>"
            );

            Galeria_Geral.setHorizontalTextPosition(SwingConstants.CENTER);
            Galeria_Geral.setVerticalTextPosition(SwingConstants.BOTTOM);
            Galeria_Geral.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

        //Estatísticas
        try {
            URL caminho = getClass().getResource("/imagens/estatisticas.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Estatísticas.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Estatísticas.setPreferredSize(new Dimension(150, 90));

            Estatísticas.setText(
                    "<html><center>Estatísticas</center></html>"
            );

            Estatísticas.setHorizontalTextPosition(SwingConstants.CENTER);
            Estatísticas.setVerticalTextPosition(SwingConstants.BOTTOM);
            Estatísticas.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

        //Comparação
        try {
            URL caminho = getClass().getResource("/imagens/comparacao.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Comparação.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Comparação.setPreferredSize(new Dimension(150, 90));

            Comparação.setText(
                    "<html><center>Comparação</center></html>"
            );

            Comparação.setHorizontalTextPosition(SwingConstants.CENTER);
            Comparação.setVerticalTextPosition(SwingConstants.BOTTOM);
            Comparação.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

        //Perfil
        try {
            URL caminho = getClass().getResource("/imagens/perfil.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Meu_Perfil.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Meu_Perfil.setPreferredSize(new Dimension(150, 90));

            Meu_Perfil.setText(
                    "<html><center>Meu<br>Perfil</center></html>"
            );

            Meu_Perfil.setHorizontalTextPosition(SwingConstants.CENTER);
            Meu_Perfil.setVerticalTextPosition(SwingConstants.BOTTOM);
            Meu_Perfil.setIconTextGap(6);

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }
        
        
        //Sair
        try {
            URL caminho = getClass().getResource("/imagens/sair.png");

            if (caminho != null) {
                ImageIcon iconeOriginal = new ImageIcon(caminho);

                Image imagem = iconeOriginal.getImage().getScaledInstance(
                        32, 32, Image.SCALE_SMOOTH
                );

                Sair.setIcon(new ImageIcon(imagem));

            } else {
                System.out.println("Imagem não encontrada!");
            }

            Sair.setPreferredSize(new Dimension(270, 40));

            Sair.setText(
                    "<html><center>Sair</center></html>"
            );

            Sair.setHorizontalTextPosition(SwingConstants.LEFT);
            Sair.setVerticalTextPosition(SwingConstants.LEFT);
            Sair.setIconTextGap(10);
            
            

        } catch (Exception e) {
            System.out.println("Erro ao configurar botão: " + e.getMessage());
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Cadastrar_Cerveja = new javax.swing.JButton();
        Minhas_Cervejas = new javax.swing.JButton();
        Galeria_Geral = new javax.swing.JButton();
        Estatísticas = new javax.swing.JButton();
        Comparação = new javax.swing.JButton();
        Meu_Perfil = new javax.swing.JButton();
        Sair = new javax.swing.JButton();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jScrollPane2.setViewportView(jTextPane1);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setBackground(new java.awt.Color(23, 23, 23));

        jPanel2.setBackground(new java.awt.Color(23, 23, 23));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));

        jLabel1.setBackground(new java.awt.Color(23, 23, 23));
        jLabel1.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(244, 235, 221));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Alma");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel2.setBackground(new java.awt.Color(23, 23, 23));
        jLabel2.setFont(new java.awt.Font("Arial Rounded MT Bold", 0, 38)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(196, 122, 32));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Cervejeira");

        jLabel5.setBackground(new java.awt.Color(23, 23, 23));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(244, 235, 221));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Sua jornada cervejeira começa aqui!");

        Cadastrar_Cerveja.setBackground(new java.awt.Color(32, 37, 31));
        Cadastrar_Cerveja.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Cadastrar_Cerveja.setForeground(new java.awt.Color(255, 255, 255));
        Cadastrar_Cerveja.setText("Cadastrar Cerveja");
        Cadastrar_Cerveja.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Cadastrar_Cerveja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cadastrar_CervejaActionPerformed(evt);
            }
        });

        Minhas_Cervejas.setBackground(new java.awt.Color(32, 37, 31));
        Minhas_Cervejas.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Minhas_Cervejas.setForeground(new java.awt.Color(255, 255, 255));
        Minhas_Cervejas.setText("Minhas Cervejas");
        Minhas_Cervejas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Minhas_Cervejas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Minhas_CervejasActionPerformed(evt);
            }
        });

        Galeria_Geral.setBackground(new java.awt.Color(32, 37, 31));
        Galeria_Geral.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Galeria_Geral.setForeground(new java.awt.Color(255, 255, 255));
        Galeria_Geral.setText("Galeria Geral");
        Galeria_Geral.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Galeria_Geral.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Galeria_GeralActionPerformed(evt);
            }
        });

        Estatísticas.setBackground(new java.awt.Color(32, 37, 31));
        Estatísticas.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Estatísticas.setForeground(new java.awt.Color(255, 255, 255));
        Estatísticas.setText("Estatísticas");
        Estatísticas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Estatísticas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EstatísticasActionPerformed(evt);
            }
        });

        Comparação.setBackground(new java.awt.Color(32, 37, 31));
        Comparação.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Comparação.setForeground(new java.awt.Color(255, 255, 255));
        Comparação.setText("Comparação");
        Comparação.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Comparação.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComparaçãoActionPerformed(evt);
            }
        });

        Meu_Perfil.setBackground(new java.awt.Color(32, 37, 31));
        Meu_Perfil.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Meu_Perfil.setForeground(new java.awt.Color(255, 255, 255));
        Meu_Perfil.setText("Meu Perfil");
        Meu_Perfil.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(245, 166, 35)));
        Meu_Perfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Meu_PerfilActionPerformed(evt);
            }
        });

        Sair.setBackground(new java.awt.Color(245, 166, 35));
        Sair.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        Sair.setForeground(new java.awt.Color(23, 23, 23));
        Sair.setText("Sair");
        Sair.setToolTipText("");
        Sair.setBorder(null);
        Sair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SairActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(146, 146, 146)
                .addComponent(Sair, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(119, 119, 119)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addGap(12, 12, 12))
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Cadastrar_Cerveja, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Estatísticas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(50, 50, 50)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(Comparação, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Minhas_Cervejas, javax.swing.GroupLayout.Alignment.LEADING))
                .addGap(50, 50, 50)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Galeria_Geral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Meu_Perfil, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Minhas_Cervejas, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                    .addComponent(Cadastrar_Cerveja, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Galeria_Geral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Estatísticas, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                    .addComponent(Comparação, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Meu_Perfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(96, 96, 96)
                .addComponent(Sair, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(159, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(159, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(66, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(67, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void Minhas_CervejasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Minhas_CervejasActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_minhas_Cervejas());
    }//GEN-LAST:event_Minhas_CervejasActionPerformed

    private void EstatísticasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EstatísticasActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_Estatistica());
    }//GEN-LAST:event_EstatísticasActionPerformed

    private void Cadastrar_CervejaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Cadastrar_CervejaActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_CadastroCerveja());
    }//GEN-LAST:event_Cadastrar_CervejaActionPerformed

    private void Galeria_GeralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Galeria_GeralActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_Galeria());
    }//GEN-LAST:event_Galeria_GeralActionPerformed

    private void ComparaçãoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComparaçãoActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_Comparar());
    }//GEN-LAST:event_ComparaçãoActionPerformed

    private void Meu_PerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Meu_PerfilActionPerformed
        Tela_Principal.frame.trocarTela(new Tela_Perfil());
    }//GEN-LAST:event_Meu_PerfilActionPerformed

    private void SairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_SairActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cadastrar_Cerveja;
    private javax.swing.JButton Comparação;
    private javax.swing.JButton Estatísticas;
    private javax.swing.JButton Galeria_Geral;
    private javax.swing.JButton Meu_Perfil;
    private javax.swing.JButton Minhas_Cervejas;
    private javax.swing.JButton Sair;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextPane jTextPane1;
    // End of variables declaration//GEN-END:variables
}
