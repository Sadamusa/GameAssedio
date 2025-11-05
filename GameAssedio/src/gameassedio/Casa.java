/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gameassedio;

import java.awt.Image;
import java.util.Objects;
import javax.swing.ImageIcon;
import javax.swing.JProgressBar;

class Casa {

    private int vita;
    private JProgressBar pgbCasa;
    private String nomeCasa;
    private javax.swing.JTextArea atxStampa;
    private Assedio form;

    public Casa(int vita, JProgressBar pgbCasa, String nomeCasa, javax.swing.JTextArea atxStampa, Assedio form) {
        this.vita = vita;
        this.pgbCasa = pgbCasa;
        this.nomeCasa = nomeCasa;
        this.atxStampa = atxStampa;
        this.form = form; // Aggiungi questo parametro
        this.pgbCasa.setMaximum(vita);
        this.pgbCasa.setValue(vita);
    }

    /**
     * Metodo per danneggiare le case
     *
     * @param danno
     */
    public void danneggia(int danno) {
        String stampa = "";
        vita -= danno;
        if (vita < 0) {
            vita = 0;
        }
        pgbCasa.setValue(vita);
        stampa += (nomeCasa + " ha subito " + danno + " danni. Vita rimanente: " + vita);
        atxStampa.append(stampa + "\n");  // Stampa nel txtArea

        // Se la casa è distrutta, segnala la distruzione e aggiorna l'immagine
        if (isDistrutta()) {
            atxStampa.append(nomeCasa + " E' STATA DISTRUTTA\n");
            aggiornaImmagine(); // Chiamo qui il metodo per aggiornare l'immagine
        }
    }

    /**
     * Metodo per le case Distrutte
     *
     * @return
     */
    public boolean isDistrutta() {
        return vita <= 0;
    }

    /**
     * Metodo reset per le case normali e il boss
     */
    public void reset() {
        if (this.getNomeCasa().equals("Casa 5 (Boss)")) {
            this.vita = 175 + 150; // Vita del boss
        } else {
            this.vita = 175; // Vita delle case normali
        }

        if (pgbCasa != null) {
            pgbCasa.setValue(pgbCasa.getMaximum());
        }

        // Ripristina l'immagine originale della casa
        if (form != null) {
            String nomeFile = "casa.png"; // Immagine predefinita per le case

            if (this.getNomeCasa().equals("Casa 5 (Boss)")) {
                nomeFile = "bossCastello.jpg"; // Immagine per il boss
            }
            //Chat GPT
            String percorso = "/gameassedio/Sprite/" + nomeFile;
            java.net.URL url = getClass().getResource(percorso);

            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

                // Qua mi ha consigliato di fare tanti if a cascata dove assegno il giusto percorso per la corretta casa
                if (this.getNomeCasa().equals("Casa 1") && form.getLblCasa1() != null) {
                    form.getLblCasa1().setIcon(new ImageIcon(img));
                } else if (this.getNomeCasa().equals("Casa 2") && form.getLblCasa2() != null) {
                    form.getLblCasa2().setIcon(new ImageIcon(img));
                } else if (this.getNomeCasa().equals("Casa 3") && form.getLblCasa3() != null) {
                    form.getLblCasa3().setIcon(new ImageIcon(img));
                } else if (this.getNomeCasa().equals("Casa 4") && form.getLblCasa4() != null) {
                    form.getLblCasa4().setIcon(new ImageIcon(img));
                } else if (this.getNomeCasa().equals("Casa 5") && form.getLblCasa5() != null) {
                    form.getLblCasa5().setIcon(new ImageIcon(img));
                } else if (this.getNomeCasa().equals("Casa 5 (Boss)") && form.getLblCasa6() != null) {
                    ImageIcon iconBoss = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/bossCastello.jpg"));
                    Image imgBoss = iconBoss.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                    form.getLblCasa6().setIcon(new ImageIcon(imgBoss));
                }

                if (atxStampa != null) {
                    atxStampa.append("Immagine di " + nomeCasa + " ripristinata.\n");
                }
            } else {
                if (atxStampa != null) {
                    atxStampa.append("ERRORE: Immagine originale di " + nomeCasa + " non trovata!\n");
                }
            }
        }
    }

    public int getVita() {
        return vita;
    }

    public JProgressBar getPgbCasa() {
        return pgbCasa;
    }

    public String getNomeCasa() {
        return nomeCasa;
    }

    public void setForm(Assedio form) {
        this.form = form;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 19 * hash + this.vita;
        hash = 19 * hash + Objects.hashCode(this.pgbCasa);
        hash = 19 * hash + Objects.hashCode(this.nomeCasa);
        hash = 19 * hash + Objects.hashCode(this.atxStampa);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Casa other = (Casa) obj;
        if (this.vita != other.vita) {
            return false;
        }
        if (!Objects.equals(this.nomeCasa, other.nomeCasa)) {
            return false;
        }
        if (!Objects.equals(this.pgbCasa, other.pgbCasa)) {
            return false;
        }
        return Objects.equals(this.atxStampa, other.atxStampa);
    }

    /**
     * Metodo per Aggiornare le immagini
     */
    public void aggiornaImmagine() {
        if (isDistrutta()) {
            try {
                //In aiuto con Forum e ChatGPT
                //Essenzialmente uso la stessa logica che ho usato nel Main ma in maniera più estesa
                //Link del Forum: https://forum.ubuntu-it.org/viewtopic.php?t=318929
                // Facciamo un debug per verificare che il codice entri in questa sezione
                atxStampa.append("Tentativo di aggiornare l'immagine di " + nomeCasa + "\n");

                // Scegli l'immagine in base al tipo di casa (normale o boss)
                String nomeFile = "casaDistrutta.png";

                // Se è il boss, usa l'immagine del boss distrutto
                if (this.getNomeCasa().equals("Casa 5 (Boss)")) {
                    nomeFile = "bossCastelloDistrutto.jpg";
                }

                // Verifichiamo che il percorso sia corretto
                String percorso = "/gameassedio/Sprite/" + nomeFile;
                java.net.URL url = getClass().getResource(percorso);

                if (url != null) {
                    ImageIcon icon = new ImageIcon(url);
                    Image img = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

                    // Aggiorniamo l'immagine in base al nome della casa
                    if (this.getNomeCasa().equals("Casa 1")) {
                        if (form.getLblCasa1() != null) {
                            form.getLblCasa1().setIcon(new ImageIcon(img));
                            atxStampa.append("Immagine di Casa 1 aggiornata\n");
                        }
                    } else if (this.getNomeCasa().equals("Casa 2")) {
                        if (form.getLblCasa2() != null) {
                            form.getLblCasa2().setIcon(new ImageIcon(img));
                            atxStampa.append("Immagine di Casa 2 aggiornata\n");
                        }
                    } else if (this.getNomeCasa().equals("Casa 3")) {
                        if (form.getLblCasa3() != null) {
                            form.getLblCasa3().setIcon(new ImageIcon(img));
                            atxStampa.append("Immagine di Casa 3 aggiornata\n");
                        }
                    } else if (this.getNomeCasa().equals("Casa 4")) {
                        if (form.getLblCasa4() != null) {
                            form.getLblCasa4().setIcon(new ImageIcon(img));
                            atxStampa.append("Immagine di Casa 4 aggiornata\n");
                        }
                    } else if (this.getNomeCasa().equals("Casa 5")) {
                        if (form.getLblCasa5() != null) {
                            form.getLblCasa5().setIcon(new ImageIcon(img));
                            atxStampa.append("Immagine di Casa 5 aggiornata\n");
                        }
                    } else if (this.getNomeCasa().equals("Casa 5 (Boss)")) {
                        if (form.getLblCasa6() != null) {
                            ImageIcon icon1 = new ImageIcon(GameAssedio.class.getResource("/gameassedio/Sprite/bossCastelloDistrutto.jpg"));
                            Image img1 = icon1.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
                            form.getLblCasa6().setIcon(new ImageIcon(img1));
                        }
                    }
                } else {
                    atxStampa.append("ERRORE: Immagine " + nomeFile + " non trovata nel percorso: " + percorso + "\n");
                }
            } catch (Exception e) {
                // Catturiamo eventuali eccezioni e le scriviamo nell'area di testo
                atxStampa.append("ERRORE durante l'aggiornamento dell'immagine: " + e.getMessage() + "\n");
                e.printStackTrace();
            }
        }
    }

    /**
     * Metodo per curare la casa di un certo numero di HP. Se la casa è già al
     * massimo, la cura non ha effetto sennò se rompe tutto
     *
     * @param quantita Punti vita da ripristinare
     */
    public void cura(int quantita) {
        if (!isDistrutta()) { // Cura solo se la casa non è distrutta
            int vitaMax = pgbCasa.getMaximum(); // Vita massima della casa
            vita += quantita;

            //Controllo che la vita non superi il massimo
            if (vita > vitaMax) {
                vita = vitaMax;
            }

            // barra della vita
            if (pgbCasa != null) {
                pgbCasa.setValue(vita);
            }

            // Debug
            atxStampa.append(nomeCasa + " è stata curata di " + quantita + " HP! Vita attuale: " + vita + "/" + vitaMax + "\n");
        }
    }

}
