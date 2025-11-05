package gameassedio;

import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * Classe Cavaliere con supporto per animazioni e proiettili
 * @author User
 */
class Cavaliere extends Thread {
    
    public static boolean finito = false;  // Flag per segnare quando l'assedio è finito
    private Villaggio villaggio;  // Villaggio che il cavaliere sta assediando
    private String nome;  // Nome del cavaliere
    private Random rand = new Random();  // Per generare numeri casuali
    
    // Nuovi campi per le animazioni e proiettili
    private JLabel lblCavaliere;  // Label del cavaliere per le animazioni
    private JLabel lblCatapulta;  // Label della catapulta associata
    private Assedio form;         // Riferimento al form
    private String colore;        // Colore del cavaliere (blue, red, verde)
    
    /**
     * Costruttore originale (mantenuto per compatibilità)
     */
    public Cavaliere(Villaggio v, String nome) {
        this.villaggio = v;
        this.nome = nome;
        this.lblCavaliere = null;
        this.lblCatapulta = null;
        this.form = null;
        this.colore = "";
    }
    
    /**
     * Nuovo costruttore con supporto per animazioni e proiettili
     * @param v Il villaggio da assediare
     * @param nome Il nome del cavaliere
     * @param lblCavaliere Label per le animazioni
     * @param lblCatapulta Label della catapulta
     * @param form Riferimento al form
     * @param colore Colore del cavaliere
     */
    public Cavaliere(Villaggio v, String nome, JLabel lblCavaliere, JLabel lblCatapulta, Assedio form, String colore) {
        this.villaggio = v;
        this.nome = nome;
        this.lblCavaliere = lblCavaliere;
        this.lblCatapulta = lblCatapulta;
        this.form = form;
        this.colore = colore;
    }
    
    /**
     * Metodo che avvia il thread del Cavaliere.
     */
    @Override
    public void run() {
        while (!villaggio.isPausa()) { // Finché il gioco non è in pausa
            // Il cavaliere esegue l'attacco finché il villaggio non è distrutto
            while (!villaggio.isDistrutto()) {
                int attaccoRandom = rand.nextInt(6); // Random per vedere la tipologia di attacco
                int danno = rand.nextInt(20) + 10;  // Calcola il danno casuale
                
                // Determina il tipo di attacco
                Proiettile.TipoAttacco tipoAttacco = Proiettile.TipoAttacco.NORMALE;
                
                // Switch per il tipo di attacco
                switch (attaccoRandom) {
                    case 0:
                        tipoAttacco = Proiettile.TipoAttacco.NORMALE;
                        lanciaProiettile(tipoAttacco);
                        villaggio.attacca(danno, nome);  // Esegue l'attacco al villaggio
                        break;
                    case 1:
                        tipoAttacco = Proiettile.TipoAttacco.AREA;
                        lanciaProiettile(tipoAttacco);
                        villaggio.attaccaArea(danno, nome);
                        break;
                    case 2:
                        tipoAttacco = Proiettile.TipoAttacco.PERFORANTE;
                        lanciaProiettile(tipoAttacco);
                        villaggio.attaccaPerforante(danno, nome);
                        break;
                    case 3: // Per rendere gli altri due attacchi più rari metto altri casi di attacco normale
                    case 4:
                    case 5:
                        tipoAttacco = Proiettile.TipoAttacco.NORMALE;
                        lanciaProiettile(tipoAttacco);
                        villaggio.attacca(danno, nome);
                        break;
                    default:
                        break;
                }
                
                try {
                    Thread.sleep(rand.nextInt(2000) + 500);  // Pausa tra gli attacchi
                } catch (InterruptedException e) {
                    e.printStackTrace();  // Gestisce eventuali errori
                }
            }
            
            // Quando l'assedio finisce
            if (!finito) {
                finito = true;
                System.out.println(nome + " ha FINITO l'assedio!");
                // Mostra il messaggio in una MessageBox
                JOptionPane.showMessageDialog(null, nome + " ha FINITO l'assedio!", "Fine Assedio", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    /**
     * Lancia un proiettile verso il villaggio
     * @param tipo Tipo di attacco
     */
    private void lanciaProiettile(Proiettile.TipoAttacco tipo) {
        // Se non abbiamo i riferimenti necessari, salta il lancio del proiettile
        if (form == null || lblCatapulta == null) {
            return;
        }
        
        try {
            // Posizione di partenza (catapulta)
            int startX = lblCatapulta.getX() + lblCatapulta.getWidth() / 2;
            int startY = lblCatapulta.getY() + lblCatapulta.getHeight() / 2;
            
            // Posizione di arrivo (casa casuale o area centrale)
            int targetX, targetY;
            String targetType = "casa"; // Default
            
            // Per attacco perforante, colpisce sempre una casa (ignora le mura)
            if (tipo == Proiettile.TipoAttacco.PERFORANTE) {
                JLabel casaTarget = scegliCasaTarget();
                if (casaTarget != null) {
                    targetX = casaTarget.getX() + casaTarget.getWidth() / 2;
                    targetY = casaTarget.getY() + casaTarget.getHeight() / 2;
                    targetType = "casa";
                } else {
                    return;
                }
            } else if (tipo == Proiettile.TipoAttacco.AREA) {
                // Per attacco area, punta al centro dell'area delle case
                targetX = form.getLblCasa6().getX() + form.getLblCasa6().getWidth() / 2;
                targetY = form.getLblCasa6().getY() + form.getLblCasa6().getHeight() / 2;
                targetType = "casa";
            } else {
                // Per attacco normale, 50% probabilità di colpire il muro
                if (villaggio.getResistenzaMura() > 0 && rand.nextInt(2) == 0) {
                    // Colpisce il muro
                    targetX = form.getLblMuro().getX() + form.getLblMuro().getWidth() / 2;
                    targetY = form.getLblMuro().getY() + form.getLblMuro().getHeight() / 2;
                    targetType = "muro";
                } else {
                    // Colpisce una casa
                    JLabel casaTarget = scegliCasaTarget();
                    if (casaTarget != null) {
                        targetX = casaTarget.getX() + casaTarget.getWidth() / 2;
                        targetY = casaTarget.getY() + casaTarget.getHeight() / 2;
                        targetType = "casa";
                    } else {
                        return;
                    }
                }
            }
            
            // Crea e aggiungi il proiettile al sistema di rendering
            Proiettile proiettile = new Proiettile(startX, startY, targetX, targetY, tipo, targetType);
            form.aggiungiProiettile(proiettile);
        } catch (Exception e) {
            // Se c'è un errore, continua senza lanciare il proiettile
            System.out.println("Errore nel lancio del proiettile: " + e.getMessage());
        }
    }
    
    /**
     * Sceglie una casa target casuale per il proiettile
     * @return JLabel della casa target
     */
    private JLabel scegliCasaTarget() {
        try {
            JLabel[] case_ = {
                form.getLblCasa1(),
                form.getLblCasa2(),
                form.getLblCasa3(),
                form.getLblCasa4(),
                form.getLblCasa5(),
                form.getLblCasa6()
            };
            
            return case_[rand.nextInt(case_.length)];
        } catch (Exception e) {
            return null;
        }
    }
    
    /**
     * Ottiene la label del cavaliere
     * @return JLabel del cavaliere
     */
    public JLabel getLblCavaliere() {
        return lblCavaliere;
    }
    
    /**
     * Ottiene il colore del cavaliere
     * @return Colore (blue, red, verde)
     */
    public String getColore() {
        return colore;
    }
}