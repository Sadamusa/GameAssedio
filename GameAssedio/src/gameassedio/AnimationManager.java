package gameassedio;

import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.Timer;

/**
 * Gestisce le animazioni idle dei cavalieri
 */
public class AnimationManager {
    
    private List<ImageIcon> framesIdle;
    private int frameCorrente;
    private JLabel label;
    private Timer timer;
    private String colore;
    private int frameCount;
    
    /**
     * Costruttore
     * @param label Label da animare
     * @param colore Colore del cavaliere (blue, red, verde)
     * @param frameCount Numero di frame disponibili
     */
    public AnimationManager(JLabel label, String colore, int frameCount) {
        this.label = label;
        this.colore = colore;
        this.frameCount = frameCount;
        this.frameCorrente = 0;
        this.framesIdle = new ArrayList<>();
        
        caricaFrames();
        avviaAnimazione();
    }
    
    /**
     * Carica i frame dell'animazione idle
     */
    private void caricaFrames() {
        for (int i = 1; i <= frameCount; i++) {
            try {
                String percorso = "";
                
                // Determina il percorso in base al colore
                if (colore.equalsIgnoreCase("blue")) {
                    percorso = "/gameassedio/Idle/knightBlueIdle" + i + ".png";
                } else if (colore.equalsIgnoreCase("red")) {
                    percorso = "/gameassedio/Idle/Idle" + i + ".png";
                } else if (colore.equalsIgnoreCase("verde")) {
                    percorso = "/gameassedio/Idle/knightVerdeIdle" + i + ".png";
                }
                
                java.net.URL url = getClass().getResource(percorso);
                if (url != null) {
                    ImageIcon icon = new ImageIcon(url);
                    Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                    framesIdle.add(new ImageIcon(img));
                } else {
                    System.out.println("Frame non trovato: " + percorso);
                }
            } catch (Exception e) {
                System.out.println("Errore nel caricamento del frame " + i + ": " + e.getMessage());
            }
        }
        
        System.out.println("Caricati " + framesIdle.size() + " frame per " + colore);
    }
    
    /**
     * Avvia l'animazione con un timer
     */
    private void avviaAnimazione() {
        if (framesIdle.isEmpty()) {
            System.out.println("Nessun frame caricato per l'animazione!");
            return;
        }
        
        // Timer che cambia frame ogni 200ms (5 fps)
        timer = new Timer(200, e -> {
            if (!framesIdle.isEmpty()) {
                frameCorrente = (frameCorrente + 1) % framesIdle.size();
                label.setIcon(framesIdle.get(frameCorrente));
            }
        });
        timer.start();
    }
    
    /**
     * Ferma l'animazione
     */
    public void ferma() {
        if (timer != null) {
            timer.stop();
        }
    }
    
    /**
     * Riprende l'animazione
     */
    public void riprendi() {
        if (timer != null && !timer.isRunning()) {
            timer.start();
        }
    }
    
    /**
     * Cambia la velocità dell'animazione
     * @param delay Ritardo in millisecondi tra i frame
     */
    public void setVelocita(int delay) {
        if (timer != null) {
            timer.setDelay(delay);
        }
    }
}