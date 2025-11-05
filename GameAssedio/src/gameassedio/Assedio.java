/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gameassedio;

import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;

/**
 * Form principale con supporto per rendering dei proiettili
 */
public class Assedio extends javax.swing.JFrame {

    JProgressBar[] listaPgb;
    private List<Proiettile> proiettili;
    private Timer timerRendering;
    private JPanel panelRendering;
    
    // Gestori animazioni
    private AnimationManager animCavaliere1;
    private AnimationManager animCavaliere2;
    private AnimationManager animCavaliere3;

    public Assedio() {
        initComponents();
        listaPgb = new JProgressBar[]{pgbCasa1, pgbCasa2, pgbCasa3, pgbCasa4, pgbCasa5, pgbCasa6};
        proiettili = new ArrayList<>();
        
        // Inizializza il sistema di rendering
        inizializzaRendering();
        
        // Inizializza le animazioni idle (assumendo 4 frame per cavaliere)
        // MODIFICA questo numero se hai più o meno frame
        animCavaliere1 = new AnimationManager(lblCavaliere1, "blue", 4);
        animCavaliere2 = new AnimationManager(lblCavaliere2, "red", 4);
        animCavaliere3 = new AnimationManager(lblCavaliere3, "verde", 4);
    }
    
    /**
     * Inizializza il sistema di rendering dei proiettili
     */
    private void inizializzaRendering() {
        // Crea un panel trasparente sopra tutto per disegnare i proiettili
        panelRendering = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Disegna tutti i proiettili attivi
                synchronized (proiettili) {
                    for (Proiettile p : proiettili) {
                        p.disegna(g);
                    }
                }
            }
        };
        panelRendering.setOpaque(false);
        panelRendering.setBounds(0, 0, 1400, 600);
        
        // Aggiungi il panel in primo piano
        getContentPane().setLayout(null);
        getContentPane().add(panelRendering);
        panelRendering.setVisible(true);
        
        // Timer per aggiornare i proiettili (60 FPS)
        timerRendering = new Timer(16, e -> {
            aggiornaProiettili();
            panelRendering.repaint();
        });
        timerRendering.start();
    }
    
    /**
     * Aggiunge un proiettile alla lista
     */
    public void aggiungiProiettile(Proiettile p) {
        synchronized (proiettili) {
            proiettili.add(p);
        }
    }
    
    /**
     * Aggiorna tutti i proiettili e rimuove quelli inattivi
     */
    private void aggiornaProiettili() {
        synchronized (proiettili) {
            // Aggiorna posizione
            for (Proiettile p : proiettili) {
                p.aggiorna();
            }
            
            // Rimuovi proiettili inattivi
            proiettili.removeIf(p -> !p.isAttivo());
        }
    }

    @SuppressWarnings("unchecked")
                                        


    // Variabili (come nel tuo codice originale)
    private Casa[] caseVillaggio;
    private Villaggio v;
    private Cavaliere c1, c2, c3;
    

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCavaliere1 = new javax.swing.JLabel();
        lblCavaliere2 = new javax.swing.JLabel();
        lblCavaliere3 = new javax.swing.JLabel();
        lblCasa2 = new javax.swing.JLabel();
        lblCasa3 = new javax.swing.JLabel();
        lblCasa5 = new javax.swing.JLabel();
        lblCasa6 = new javax.swing.JLabel();
        lblCasa4 = new javax.swing.JLabel();
        pgbCasa6 = new javax.swing.JProgressBar();
        pgbCasa5 = new javax.swing.JProgressBar();
        pgbCasa3 = new javax.swing.JProgressBar();
        pgbCasa4 = new javax.swing.JProgressBar();
        pgbCasa2 = new javax.swing.JProgressBar();
        pgbCasa1 = new javax.swing.JProgressBar();
        btnStart = new javax.swing.JButton();
        lblCatapulta1 = new javax.swing.JLabel();
        lblCatapulta2 = new javax.swing.JLabel();
        lblCatapulta3 = new javax.swing.JLabel();
        lblMuro = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        atxStampa = new javax.swing.JTextArea();
        btnReset = new javax.swing.JButton();
        lblCasa1 = new javax.swing.JLabel();
        lblCuratore = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblCavaliere1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Idle/knightBlueIdle1.png"))); // NOI18N

        lblCavaliere2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Idle/Idle1.png"))); // NOI18N

        lblCavaliere3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Idle/knightVerdeIdle1.png"))); // NOI18N

        lblCasa2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/casa.png"))); // NOI18N

        lblCasa3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/casa.png"))); // NOI18N

        lblCasa5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/casa.png"))); // NOI18N

        lblCasa6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/bossCastello.jpg"))); // NOI18N

        lblCasa4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/casa.png"))); // NOI18N

        btnStart.setText("START");
        btnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStartActionPerformed(evt);
            }
        });

        lblCatapulta1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Catapulta/CatapultaPNG.png"))); // NOI18N

        lblCatapulta2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Catapulta/CatapultaPNG.png"))); // NOI18N

        lblCatapulta3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Catapulta/CatapultaPNG.png"))); // NOI18N

        lblMuro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/muro.png"))); // NOI18N
        lblMuro.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        atxStampa.setColumns(20);
        atxStampa.setRows(5);
        jScrollPane2.setViewportView(atxStampa);

        btnReset.setText("RESET");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        lblCasa1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/casa.png"))); // NOI18N

        lblCuratore.setIcon(new javax.swing.ImageIcon(getClass().getResource("/gameassedio/Sprite/curatore.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblCatapulta1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCavaliere2, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(lblCatapulta2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCavaliere3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCavaliere1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(lblCatapulta3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(160, 160, 160)
                        .addComponent(lblMuro, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblCasa1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lblCasa6, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lblCasa2, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pgbCasa1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(pgbCasa6, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(pgbCasa2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblCasa3, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(42, 42, 42)
                        .addComponent(lblCasa5, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(120, 120, 120)
                                .addComponent(lblCuratore, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblCasa4, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(pgbCasa3, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(pgbCasa5, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(pgbCasa4, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(100, 100, 100)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblCatapulta1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addComponent(lblCavaliere2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(200, 200, 200)
                        .addComponent(lblCatapulta2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(334, 334, 334)
                        .addComponent(lblCavaliere3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(lblCavaliere1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(390, 390, 390)
                        .addComponent(lblCatapulta3, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblMuro, javax.swing.GroupLayout.PREFERRED_SIZE, 524, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCasa1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(lblCasa6, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblCasa2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pgbCasa1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pgbCasa6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pgbCasa2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(lblCasa3, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblCasa5, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCuratore, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(lblCasa4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(2, 2, 2)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pgbCasa3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pgbCasa5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pgbCasa4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
        v = new Villaggio(175, listaPgb, atxStampa, this);
        caseVillaggio = v.getCaseVillaggio();
        
        // Crea cavalieri con riferimenti per animazioni e proiettili
        c1 = new Cavaliere(v, "Bertoldo", lblCavaliere1, lblCatapulta1, this, "blue");
        c2 = new Cavaliere(v, "Astolfo", lblCavaliere2, lblCatapulta2, this, "red");
        c3 = new Cavaliere(v, "Rolando", lblCavaliere3, lblCatapulta3, this, "verde");
        
        c1.start();
        c2.start();
        c3.start();

        atxStampa.setText("");
        
        // Avvia le animazioni
        if (animCavaliere1 != null) animCavaliere1.riprendi();
        if (animCavaliere2 != null) animCavaliere2.riprendi();
        if (animCavaliere3 != null) animCavaliere3.riprendi();
    }//GEN-LAST:event_btnStartActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        // Resetta il villaggio
        v.reset();

        // Resetta le progress bar
        for (JProgressBar pgb : listaPgb) {
            pgb.setValue(pgb.getMaximum());
        }

        // Pulisce i proiettili
        synchronized (proiettili) {
            proiettili.clear();
        }

        atxStampa.setText("");
        Cavaliere.finito = false;
        atxStampa.append("Assedio resettato. Puoi iniziare di nuovo.\n");
    }//GEN-LAST:event_btnResetActionPerformed

    public JLabel getLblCasa1() {
        return lblCasa1;
    }
    public void setLblCasa1(JLabel lblCasa1) {
        this.lblCasa1 = lblCasa1;
    }

    public JLabel getLblCasa2() {
        return lblCasa2;
    }
    public void setLblCasa2(JLabel lblCasa2) {
        this.lblCasa2 = lblCasa2;
    }

    public JLabel getLblCasa3() {
        return lblCasa3;
    }
    public void setLblCasa3(JLabel lblCasa3) {
        this.lblCasa3 = lblCasa3;
    }

    public JLabel getLblCasa4() {
        return lblCasa4;
    }
    public void setLblCasa4(JLabel lblCasa4) {
        this.lblCasa4 = lblCasa4;
    }

    public JLabel getLblCasa5() {
        return lblCasa5;
    }
    public void setLblCasa5(JLabel lblCasa5) {
        this.lblCasa5 = lblCasa5;
    }

    public JLabel getLblCasa6() {
        return lblCasa6;
    }
    public void setLblCasa6(JLabel lblCasa6) {
        this.lblCasa6 = lblCasa6;
    }

    public JLabel getLblCatapulta1() {
        return lblCatapulta1;
    }
    public void setLblCatapulta1(JLabel lblCatapulta1) {
        this.lblCatapulta1 = lblCatapulta1;
    }

    public JLabel getLblCatapulta2() {
        return lblCatapulta2;
    }
    public void setLblCatapulta2(JLabel lblCatapulta2) {
        this.lblCatapulta2 = lblCatapulta2;
    }

    public JLabel getLblCatapulta3() {
        return lblCatapulta3;
    }
    public void setLblCatapulta3(JLabel lblCatapulta3) {
        this.lblCatapulta3 = lblCatapulta3;
    }

    public JLabel getLblCavaliere1() {
        return lblCavaliere1;
    }
    public void setLblCavaliere1(JLabel lblCavaliere1) {
        this.lblCavaliere1 = lblCavaliere1;
    }
    
    public JLabel getLblCavaliere2() {
        return lblCavaliere2;
    }
    public void setLblCavaliere2(JLabel lblCavaliere2) {
        this.lblCavaliere2 = lblCavaliere2;
    }

    public JLabel getLblCavaliere3() {
        return lblCavaliere3;
    }
    public void setLblCavaliere3(JLabel lblCavaliere3) {
        this.lblCavaliere3 = lblCavaliere3;
    }

    public JLabel getLblCuratore() {
        return lblCuratore;
    }
    public void setLblCuratore(JLabel lblCuratore) {
        this.lblCuratore = lblCuratore;
    }

    public JLabel getLblMuro() {
        return lblMuro;
    }
    public void setLblMuro(JLabel lblMuro) {
        this.lblMuro = lblMuro;
    }

    

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea atxStampa;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnStart;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCasa1;
    private javax.swing.JLabel lblCasa2;
    private javax.swing.JLabel lblCasa3;
    private javax.swing.JLabel lblCasa4;
    private javax.swing.JLabel lblCasa5;
    private javax.swing.JLabel lblCasa6;
    private javax.swing.JLabel lblCatapulta1;
    private javax.swing.JLabel lblCatapulta2;
    private javax.swing.JLabel lblCatapulta3;
    private javax.swing.JLabel lblCavaliere1;
    private javax.swing.JLabel lblCavaliere2;
    private javax.swing.JLabel lblCavaliere3;
    private javax.swing.JLabel lblCuratore;
    private javax.swing.JLabel lblMuro;
    private javax.swing.JProgressBar pgbCasa1;
    private javax.swing.JProgressBar pgbCasa2;
    private javax.swing.JProgressBar pgbCasa3;
    private javax.swing.JProgressBar pgbCasa4;
    private javax.swing.JProgressBar pgbCasa5;
    private javax.swing.JProgressBar pgbCasa6;
    // End of variables declaration//GEN-END:variables
}
