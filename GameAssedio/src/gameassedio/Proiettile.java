package gameassedio;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.Point;
import javax.swing.ImageIcon;

/**
 * Classe che rappresenta un proiettile animato che si muove sullo schermo
 */
public class Proiettile {
    
    private double x, y;           // Posizione corrente
    private double targetX, targetY; // Posizione di destinazione
    private double velocita;        // Velocità del proiettile
    private boolean attivo;         // Se il proiettile è ancora in movimento
    private boolean colpito;        // Se ha colpito il target
    private Image immagine;         // Immagine del proiettile
    private TipoAttacco tipo;       // Tipo di attacco
    private String target;          // Tipo di target (casa, muro)
    
    // Enum per i tipi di attacco
    public enum TipoAttacco {
        NORMALE,
        AREA,
        PERFORANTE
    }
    
    /**
     * Costruttore del proiettile
     */
    public Proiettile(int startX, int startY, int targetX, int targetY, TipoAttacco tipo) {
        this.x = startX;
        this.y = startY;
        this.targetX = targetX;
        this.targetY = targetY;
        this.velocita = 8.0; // Aumentata la velocità
        this.attivo = true;
        this.colpito = false;
        this.tipo = tipo;
        this.target = "casa"; // Default
        
        // Carica l'immagine in base al tipo di attacco
        caricaImmagine();
    }
    
    /**
     * Costruttore con target specifico
     */
    public Proiettile(int startX, int startY, int targetX, int targetY, TipoAttacco tipo, String target) {
        this(startX, startY, targetX, targetY, tipo);
        this.target = target;
    }
    
    /**
     * Carica l'immagine del proiettile in base al tipo
     */
    private void caricaImmagine() {
        try {
            String percorso = "";
            switch (tipo) {
                case NORMALE:
                    percorso = "/gameassedio/Sprite/proiettile.png";
                    break;
                case AREA:
                    percorso = "/gameassedio/Sprite/proiettileArea.png";
                    break;
                case PERFORANTE:
                    percorso = "/gameassedio/Sprite/proiettilePerforante.png";
                    break;
            }
            
            java.net.URL url = getClass().getResource(percorso);
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                immagine = icon.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
            }
        } catch (Exception e) {
            // Se non trova l'immagine, immagine rimane null e verrà disegnato un cerchio
            System.out.println("Immagine proiettile non trovata: " + e.getMessage());
        }
    }
    
    /**
     * Aggiorna la posizione del proiettile
     */
    public void aggiorna() {
        if (!attivo) return;
        
        // Calcola la direzione
        double dx = targetX - x;
        double dy = targetY - y;
        double distanza = Math.sqrt(dx * dx + dy * dy);
        
        // Se è arrivato a destinazione
        if (distanza < velocita) {
            x = targetX;
            y = targetY;
            attivo = false;
            colpito = true; // Segna che ha colpito
            return;
        }
        
        // Normalizza e muovi
        dx = (dx / distanza) * velocita;
        dy = (dy / distanza) * velocita;
        
        x += dx;
        y += dy;
    }
    
    /**
     * Disegna il proiettile
     */
    public void disegna(Graphics g) {
        if (!attivo) return;
        
        if (immagine != null) {
            // Disegna l'immagine
            g.drawImage(immagine, (int)x - 15, (int)y - 15, null);
        } else {
            // Disegna un cerchio colorato se non c'è immagine
            switch (tipo) {
                case NORMALE:
                    g.setColor(java.awt.Color.GRAY);
                    break;
                case AREA:
                    g.setColor(java.awt.Color.ORANGE);
                    break;
                case PERFORANTE:
                    g.setColor(java.awt.Color.RED);
                    break;
            }
            g.fillOval((int)x - 10, (int)y - 10, 20, 20);
            g.setColor(java.awt.Color.BLACK);
            g.drawOval((int)x - 10, (int)y - 10, 20, 20);
        }
    }
    
    /**
     * Verifica se il proiettile è ancora attivo
     */
    public boolean isAttivo() {
        return attivo;
    }
    
    /**
     * Verifica se il proiettile ha appena colpito il target
     */
    public boolean haColpito() {
        return colpito;
    }
    
    /**
     * Resetta il flag di colpito (usato dopo aver creato l'esplosione)
     */
    public void resetColpito() {
        colpito = false;
    }
    
    /**
     * Ottiene la posizione corrente
     */
    public Point getPosizione() {
        return new Point((int)x, (int)y);
    }
    
    /**
     * Ottiene il tipo di attacco
     */
    public TipoAttacco getTipo() {
        return tipo;
    }
    
    /**
     * Ottiene il target
     */
    public String getTarget() {
        return target;
    }
}