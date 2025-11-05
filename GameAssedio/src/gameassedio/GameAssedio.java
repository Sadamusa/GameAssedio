/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gameassedio;

import java.awt.Image;
import javax.swing.ImageIcon;

public class GameAssedio {

    public static void main(String[] args) {
        Assedio form = new Assedio();
        form.setVisible(true);
        
        // Carica e scala le immagini per le etichette già dichiarate nel form
        //CAVALIERE 1
        ImageIcon icon1 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Idle/knightBlueIdle1.png"));
        Image img1 = icon1.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        form.getLblCavaliere1().setIcon(new ImageIcon(img1)); // Modifica lblCavaliere1 con l'immagine
        //CAVALIERE 2
        ImageIcon icon2 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Idle/Idle1.png"));
        Image img2 = icon2.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        form.getLblCavaliere2().setIcon(new ImageIcon(img2)); // Modifica lblCavaliere2 con l'immagine
        //CAVALIERE 3
        ImageIcon icon3 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Idle/knightVerdeIdle1.png"));
        Image img3 = icon3.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        form.getLblCavaliere3().setIcon(new ImageIcon(img3)); // Modifica lblCavaliere3 con l'immagine
        //CATAPULTE
        ImageIcon icon4 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Catapulta/CatapultaPNG.png"));
        Image img4 = icon4.getImage().getScaledInstance(75, 75, Image.SCALE_SMOOTH);
        form.getLblCatapulta1().setIcon(new ImageIcon(img4)); // Modifica catapulta con l'immagine
        form.getLblCatapulta2().setIcon(new ImageIcon(img4)); // Modifica catapulta con l'immagine
        form.getLblCatapulta3().setIcon(new ImageIcon(img4)); // Modifica catapulta con l'immagineIdle
        //MURO
        ImageIcon icon5 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/muro.png"));
        Image img5 = icon5.getImage().getScaledInstance(120, 500, Image.SCALE_SMOOTH);
        form.getLblMuro().setIcon(new ImageIcon(img5)); // Modifica lblMuro con l'immagine
        //CASE
        ImageIcon icon6 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/casa.png"));
        Image img6 = icon6.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        form.getLblCasa1().setIcon(new ImageIcon(img6));
        form.getLblCasa2().setIcon(new ImageIcon(img6)); // Modifica CASE con l'immagine
        form.getLblCasa3().setIcon(new ImageIcon(img6)); // Modifica CASE con l'immagine
        form.getLblCasa4().setIcon(new ImageIcon(img6)); // Modifica CASE con l'immagine
        form.getLblCasa5().setIcon(new ImageIcon(img6)); // Modifica CASE con l'immagine
        //BOSS
        ImageIcon icon7 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/bossCastello.jpg"));
        Image img7 = icon7.getImage().getScaledInstance(220, 200, Image.SCALE_SMOOTH);
        form.getLblCasa6().setIcon(new ImageIcon(img7)); // Modifica lblMuro con l'immagine
        //CURATORE
        ImageIcon icon8 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/curatore.png"));
        Image img8 = icon8.getImage().getScaledInstance(form.getLblCuratore().getWidth(), form.getLblCuratore().getHeight(), Image.SCALE_SMOOTH);
        form.getLblCuratore().setIcon(new ImageIcon(img8)); // Modifica lvlCuratore con l'immagine

    }
}
