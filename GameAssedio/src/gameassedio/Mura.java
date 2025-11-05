/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gameassedio;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;

class Mura {

    private int resistenza; // Essenzialmente è la vita
    private double percentualeAssorbimento;
    private JProgressBar pgbMura; // Progress bar per visualizzare la resistenza
    private JLabel lblMura; // Label per l'immagine delle mura
    private JTextArea atxStampa; // Area di testo per messaggi
    private boolean statoVisualizzato; // Flag per evitare messaggi ripetuti
    private boolean distrutte; // Flag per indicare se le mura sono distrutte

    /**
     * Costruttor
     */
    public Mura() {
        this.resistenza = 500;
        this.percentualeAssorbimento = 0.35;
        this.statoVisualizzato = false;
        this.distrutte = false;
    }

    /**
     * Costruttore 2 che richiamo con i componenti del Form
     *
     * @param pgbMura progress bar per visualizzare la resistenza
     * @param lblMura label per l'immagine delle mura
     * @param atxStampa area di testo per messaggi
     */
    public Mura(JProgressBar pgbMura, JLabel lblMura, JTextArea atxStampa) {
        this.resistenza = 500;
        this.percentualeAssorbimento = 0.35;
        this.pgbMura = pgbMura;
        this.lblMura = lblMura;
        this.atxStampa = atxStampa;
        this.statoVisualizzato = false;
        this.distrutte = false;

        // Inizializza la progress bar
        if (pgbMura != null) {
            pgbMura.setMaximum(500);
            pgbMura.setValue(500);
        }
    }

    /**
     * Metodo per gestire il danno con le mura
     *
     * @param danno
     * @return danno effettivo
     */
    public synchronized double subisciDanno(int danno) {
        Integer dannoRidotto = danno * (int) percentualeAssorbimento;
        Integer dannoEffettivo = danno - dannoRidotto;

        // Se non è distrutto allora assorbire parte del danno
        if (resistenza > 0) {
            resistenza -= dannoEffettivo;

            //resistenza non va sotto zero
            if (resistenza <= 0) {
                resistenza = 0;
                distrutte = true;
            }

            // Aggiorna la progress bar se disponibile
            if (pgbMura != null) {
                pgbMura.setValue((int) resistenza);
            }

            // Stampa info sul danno se disponibile l'area di testo
            if (atxStampa != null) {
                atxStampa.append("Le mura hanno subito " + dannoEffettivo + " danni. Resistenza rimanente: " + resistenza + "\n");
            }

            // Controlo x le mura sono appena state distrutte
            if (isDistrutte() && !statoVisualizzato) {
                if (atxStampa != null) {
                    atxStampa.append("LE MURA SONO STATE DISTRUTTE!\n");
                }
                aggiornaImmagine();
                statoVisualizzato = true; // Impediamo che il messaggio venga visualizzato più volte
            }

            return dannoEffettivo;
        }

        // Se le mura sono già distrutte, non assorbono il danno 
        return danno;
    }

    /**
     * Metodo per gestire le Mura Distrutte
     *
     * @return true se le mura sono distrutte
     */
    public synchronized boolean isDistrutte() {
        return resistenza <= 0 || distrutte; //ChatGpt
    }

    /**
     * Metodo per ottenere la resistenza attuale
     *
     * @return resistenza attuale
     */
    public int getResistenza() {
        return (int) resistenza;
    }

    /**
     * Rende invisibile l'immagine delle mura
     */
    public void Invisibile() {
        if (lblMura != null) {
            lblMura.setVisible(false);
        }
    }

    /**
     * Metodo per aggiornare l'immagine delle mura quando vengono distrutte
     */
    public void aggiornaImmagine() {
        //Link al Form: https://www.hwupgrade.it/forum/archive/index.php/t-1755521.html
        //Aiuto anche di ChatGPT
        if (lblMura != null && isDistrutte()) {
            try {
                // Debug
                if (atxStampa != null) {
                    atxStampa.append("Aggiornamento immagine delle mura...\n");
                }

                // Carica l'immagine delle mura distrutte
                String percorso = "/gameassedio/Sprite/muroRotto.png";
                java.net.URL url = getClass().getResource(percorso);

                if (url != null) {
                    ImageIcon icon = new ImageIcon(url);

                    // Mantieni le dimensioni originali della label
                    int width = lblMura.getWidth();
                    int height = lblMura.getHeight();

                    if (width <= 0) {
                        width = icon.getIconWidth();
                    }
                    if (height <= 0) {
                        height = icon.getIconHeight();
                    }

                    Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    lblMura.setIcon(new ImageIcon(img));

                    if (atxStampa != null) {
                        atxStampa.append("Immagine delle mura aggiornata con successo\n");
                    }
                }
            } catch (Exception e) {
                // Gestione eccezioni
                if (atxStampa != null) {
                    atxStampa.append("ERRORE durante l'aggiornamento dell'immagine delle mura: " + e.getMessage() + "\n");
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Metodo reset per le mura
     */
    public void reset() {
        this.resistenza = 500;
        this.statoVisualizzato = false;
        this.distrutte = false;

        if (pgbMura != null) {
            pgbMura.setValue(pgbMura.getMaximum());
        }

        // Reimpostare l'immagine originale
        if (lblMura != null) {
            lblMura.setVisible(true); // visibile

            String percorso = "/gameassedio/Sprite/muro.png";
            java.net.URL url = getClass().getResource(percorso);

            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(lblMura.getWidth(), lblMura.getHeight(), Image.SCALE_SMOOTH);
                lblMura.setIcon(new ImageIcon(img));

                if (atxStampa != null) {
                    atxStampa.append("ERRORE durante il reset dell'immagine");
                }
            }

        }
    }

    /**
     * Metodo per impostare i componenti UI dopo la creazione
     *
     * @param pgbMura progress bar
     * @param lblMura label per l'immagine
     * @param atxStampa area di testo
     */
    public void setPgbMura(JProgressBar pgbMura, JLabel lblMura, JTextArea atxStampa) {
        this.pgbMura = pgbMura;
        this.lblMura = lblMura;
        this.atxStampa = atxStampa;

        // Inizializza la progress bar
        if (pgbMura != null) {
            pgbMura.setMaximum(500);
            pgbMura.setValue((int) resistenza);
        }
    }
}
