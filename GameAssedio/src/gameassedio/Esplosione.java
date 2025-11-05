package gameassedio;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.AlphaComposite;
import javax.swing.ImageIcon;

/**
 * Classe che rappresenta un'esplosione animata
 */
public class Esplosione {
    
    private int x, y;               // Posizione dell'esplosione
    private int frameCorrente;      // Frame corrente dell'animazione
    private int frameMax;           // Numero massimo di frame
    private boolean attiva;         // Se l'esplosione è ancora attiva
    private Image[] framesEsplosione; // Frame dell'animazione
    private float scala;            // Scala dell'esplosione
    private TipoEsplosione tipo;    // Tipo di esplosione
    
    public enum TipoEsplosione {
        NORMALE,        // Esplosione standard
        AREA,           // Esplosione più grande per attacco area
        PERFORANTE,     // Esplosione rossa per attacco perforante
        MURO            // Effetto speciale sul muro
    }
    
    /**
     * Costruttore dell'esplosione
     */
    public Esplosione(int x, int y, TipoEsplosione tipo) {
        this.x = x;
        this.y = y;
        this.tipo = tipo;
        this.frameCorrente = 0;
        this.frameMax = 8; // 8 frame per l'animazione
        this.attiva = true;
        
        // Imposta la scala in base al tipo
        switch (tipo) {
            case AREA:
                this.scala = 2.0f; // Più grande
                break;
            case MURO:
                this.scala = 1.5f;
                break;
            default:
                this.scala = 1.0f;
                break;
        }
        
        caricaFrames();
    }
    
    /**
     * Carica i frame dell'esplosione
     */
    private void caricaFrames() {
        framesEsplosione = new Image[frameMax];
        
        // Tenta di caricare immagini personalizzate
        boolean immaginiCaricate = false;
        try {
            for (int i = 0; i < frameMax; i++) {
                String percorso = "/gameassedio/Sprite/esplosione" + (i + 1) + ".png";
                java.net.URL url = getClass().getResource(percorso);
                if (url != null) {
                    ImageIcon icon = new ImageIcon(url);
                    int size = (int)(50 * scala);
                    framesEsplosione[i] = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
                    immaginiCaricate = true;
                }
            }
        } catch (Exception e) {
            System.out.println("Immagini esplosione non trovate, uso grafica procedurale");
        }
        
        // Se non ci sono immagini, framesEsplosione sarà null e useremo la grafica procedurale
        if (!immaginiCaricate) {
            framesEsplosione = null;
        }
    }
    
    /**
     * Aggiorna l'animazione
     */
    public void aggiorna() {
        frameCorrente++;
        if (frameCorrente >= frameMax) {
            attiva = false;
        }
    }
    
    /**
     * Disegna l'esplosione
     */
    public void disegna(Graphics g) {
        if (!attiva) return;
        
        Graphics2D g2d = (Graphics2D) g;
        
        // Se abbiamo i frame caricati, usali
        if (framesEsplosione != null && framesEsplosione[frameCorrente] != null) {
            // Applica trasparenza basata sul frame
            float alpha = 1.0f - (frameCorrente / (float)frameMax);
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
            
            int size = (int)(50 * scala);
            g2d.drawImage(framesEsplosione[frameCorrente], x - size/2, y - size/2, null);
            
            // Ripristina compositing
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
        } else {
            // Disegna esplosione procedurale
            disegnaEsplosioneProceduale(g2d);
        }
    }
    
    /**
     * Disegna un'esplosione procedurale (senza immagini)
     */
    private void disegnaEsplosioneProceduale(Graphics2D g2d) {
        // Calcola dimensioni e trasparenza
        float progresso = frameCorrente / (float)frameMax;
        float alpha = 1.0f - progresso;
        int baseSize = (int)(30 * scala);
        int currentSize = (int)(baseSize * (1 + progresso * 2));
        
        // Applica trasparenza
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        
        // Colore in base al tipo
        Color coloreEsterno, coloreInterno;
        switch (tipo) {
            case AREA:
                coloreEsterno = new Color(255, 100, 0); // Arancione
                coloreInterno = new Color(255, 200, 0); // Giallo
                break;
            case PERFORANTE:
                coloreEsterno = new Color(200, 0, 0); // Rosso scuro
                coloreInterno = new Color(255, 50, 50); // Rosso chiaro
                break;
            case MURO:
                coloreEsterno = new Color(150, 150, 150); // Grigio
                coloreInterno = new Color(200, 200, 200); // Grigio chiaro
                break;
            default:
                coloreEsterno = new Color(255, 150, 0); // Arancione
                coloreInterno = new Color(255, 255, 0); // Giallo
                break;
        }
        
        // Disegna cerchi concentrici
        g2d.setColor(coloreEsterno);
        g2d.fillOval(x - currentSize, y - currentSize, currentSize * 2, currentSize * 2);
        
        g2d.setColor(coloreInterno);
        int innerSize = (int)(currentSize * 0.6);
        g2d.fillOval(x - innerSize, y - innerSize, innerSize * 2, innerSize * 2);
        
        // Disegna "raggi" per effetto più dinamico
        if (frameCorrente < frameMax / 2) {
            g2d.setColor(coloreInterno);
            for (int i = 0; i < 8; i++) {
                double angolo = (Math.PI * 2 * i) / 8;
                int x1 = x + (int)(Math.cos(angolo) * currentSize * 0.5);
                int y1 = y + (int)(Math.sin(angolo) * currentSize * 0.5);
                int x2 = x + (int)(Math.cos(angolo) * currentSize * 1.2);
                int y2 = y + (int)(Math.sin(angolo) * currentSize * 1.2);
                g2d.drawLine(x1, y1, x2, y2);
            }
        }
        
        // Ripristina compositing
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
    }
    
    /**
     * Verifica se l'esplosione è ancora attiva
     */
    public boolean isAttiva() {
        return attiva;
    }
}