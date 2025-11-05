/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gameassedio;

import javax.swing.JProgressBar;
import java.util.Random;
import javax.swing.JTextArea;

class Villaggio {

    private Mura mura;
    private Boolean pausa = false;
    private Casa[] caseVillaggio;
    private JTextArea atxStampa;
    private Assedio form;
    private Difensore difensore;

    /**
     * Costruttore del villaggio
     *
     * @param vitaBaseCasa vita base delle case normali
     * @param arrayPgb array di progress bar per le case
     * @param atxStampa area di testo per i messaggi
     * @param form riferimento al form principale
     */
    public Villaggio(int vitaBaseCasa, JProgressBar[] arrayPgb, JTextArea atxStampa, Assedio form) {
        this.form = form;
        this.atxStampa = atxStampa;

        this.mura = new Mura(null, form.getLblMuro(), atxStampa);
        this.caseVillaggio = new Casa[6];

        for (int i = 0; i < 5; i++) {
            caseVillaggio[i] = new Casa(vitaBaseCasa, arrayPgb[i], "Casa " + (i + 1), atxStampa, form);
        }
        caseVillaggio[5] = new Casa(vitaBaseCasa + 150, arrayPgb[5], "Casa 5 (Boss)", atxStampa, form);

        // Avvia il difensore quando il villaggio è creato
        difensore = new Difensore(this);
        difensore.start();
    }

    /**
     * Metodo per gestire gli attacchi normali
     *
     * @param danno danno inflitto dall'attacco
     * @param nomeCavaliere nome del cavaliere che attacca
     */
    public synchronized void attacca(int danno, String nomeCavaliere) {
        Random rand = new Random();
        boolean colpisceCase = rand.nextInt(2) == 0;  // 50% di probabilità che colpisca le case

        if (!mura.isDistrutte()) {
            // Se le mura non sono distrutte, calcola il danno alle mura
            int dannoEffettivo = (int) (mura.subisciDanno(danno));

            if (colpisceCase) {
                // Se l'attacco colpisce una casa, sceglie una casa valida e la danneggia
                Casa casaColpita = scegliCasaValida();
                if (casaColpita != null) {
                    stampaAttaccoCasa(nomeCavaliere, casaColpita, dannoEffettivo);
                    casaColpita.danneggia(dannoEffettivo);
                }
            } else {
                // Se l'attacco colpisce le mura
                stampaAttaccoMura(nomeCavaliere, dannoEffettivo);
            }
        } else {
            // Se le mura sono distrutte, l'attacco va direttamente su una casa
            Casa casaColpita = scegliCasaValida();
            if (casaColpita != null) {
                stampaAttaccoCasa(nomeCavaliere, casaColpita, danno);
                casaColpita.danneggia(danno);
            }
        }

        // Controllo se tutte le case sono distrutte per dichiarare la vittoria
        verificaStatoVillaggio();
    }

    /**
     * Metodo per gestire gli attacchi ad area (attacca tutte le case)
     *
     * @param danno danno inflitto dall'attacco
     * @param nomeCavaliere nome del cavaliere che attacca
     */
    public synchronized void attaccaArea(int danno, String nomeCavaliere) {
        Random rand = new Random();
        boolean colpisceCase = rand.nextInt(2) == 0;  // 50% di probabilità che colpisca le case

        if (!mura.isDistrutte()) {
            int dannoEffettivo = (int) (mura.subisciDanno(danno));

            if (colpisceCase) {
                String messaggio = "Il cavaliere " + nomeCavaliere + " ha eseguito un ATTACCO AD AREA";
                atxStampa.append(messaggio + "\n");

                // Attacco ad area, tutte le case ancora in piedi sono danneggiate
                for (Casa casaColpita : caseVillaggio) {
                    if (casaColpita != null && !casaColpita.isDistrutta()) {
                        stampaAttaccoCasa(nomeCavaliere, casaColpita, dannoEffettivo);
                        casaColpita.danneggia(dannoEffettivo);
                    }
                }
            } else {
                // Se colpisce le mura
                stampaAttaccoMura(nomeCavaliere, dannoEffettivo);
            }
        } else {
            // Se le mura sono distrutte, l'attacco va direttamente su tutte le case
            String messaggio = "Il cavaliere " + nomeCavaliere + " ha eseguito un ATTACCO AD AREA";
            atxStampa.append(messaggio + "\n");

            for (Casa casaColpita : caseVillaggio) {
                if (casaColpita != null && !casaColpita.isDistrutta()) {
                    stampaAttaccoCasa(nomeCavaliere, casaColpita, danno);
                    casaColpita.danneggia(danno);
                }
            }
        }

        // Controllo se tutte le case sono distrutte per dichiarare la vittoria
        verificaStatoVillaggio();
    }

    /**
     * Metodo per gli attacchi perforanti (ignorano le mura e colpiscono solo
     * una casa)
     *
     * @param danno danno inflitto dall'attacco
     * @param nomeCavaliere nome del cavaliere che attacca
     */
    public synchronized void attaccaPerforante(int danno, String nomeCavaliere) {
        // L'attacco perforante ignora le mura e colpisce direttamente una casa
        Casa casaColpita = scegliCasaValida();
        if (casaColpita != null) {
            String messaggio = nomeCavaliere + " ha eseguito un attacco PERFORANTE e ha colpito " + casaColpita.getNomeCasa() + " per " + danno + " danni!";
            atxStampa.append(messaggio + "\n");  // Stampa nel JTextArea anche per  lo debug
            casaColpita.danneggia(danno);
        }

        // Control se tutte le case sono distrutte per dichiarare la vittoria
        verificaStatoVillaggio();
    }

    /**
     * Metodo per scegliere una casa valida da attaccare (non distrutta)
     *
     * @return una casa non distrutta o null se tutte le case sono distrutte
     */
    private synchronized Casa scegliCasaValida() {
        // Creo una lista di case non distrutte
        java.util.List<Casa> caseValide = new java.util.ArrayList<>();

        for (Casa casa : caseVillaggio) {
            if (casa != null && !casa.isDistrutta()) {
                caseValide.add(casa);
            }
        }

        // Se non ci sono case valide, ritorna null
        if (caseValide.isEmpty()) {
            return null;
        }

        // Altrimenti, scegli una casa casuale tra quelle valide
        Random rand = new Random();
        return caseValide.get(rand.nextInt(caseValide.size()));
    }

    /**
     * Metodo per stampare il messaggio di attacco su una casa
     *
     * @param nomeCavaliere nome del cavaliere che attacca
     * @param casaColpita casa che è stata colpita
     * @param danno danno inflitto
     */
    private void stampaAttaccoCasa(String nomeCavaliere, Casa casaColpita, int danno) {
        String messaggio;
        if (mura.isDistrutte()) {
            messaggio = nomeCavaliere + " ha superato le mura distrutte e ha colpito " + casaColpita.getNomeCasa() + " per " + danno + " danni!";
        } else {
            messaggio = nomeCavaliere + " ha superato le difese e ha colpito " + casaColpita.getNomeCasa() + " per " + danno + " danni!";
        }
        atxStampa.append(messaggio + "\n");  // Stampa nel JTextArea sempre per il debug
    }

    /**
     * Metodo per stampare il messaggio di attacco sulle mura
     *
     * @param nomeCavaliere nome del cavaliere che attacca
     * @param dannoEffettivo danno effettivo inflitto alle mura
     */
    private void stampaAttaccoMura(String nomeCavaliere, int dannoEffettivo) {
        String messaggio = nomeCavaliere + " ha colpito le MURA. Danno ridotto a " + dannoEffettivo + " (35%)";
        atxStampa.append(messaggio + "\n");  // Stampa nel JTextArea

        if (mura.getResistenza() > 0) {
            messaggio = "Resistenza del muro: " + mura.getResistenza();
            atxStampa.append(messaggio + "\n");
        } else {
            messaggio = "IL MURO È CADUTO";
            atxStampa.append(messaggio + "\n");

            // Aggiorna l'immagine delle mura distrutte
            mura.aggiornaImmagine();
        }
    }

    /**
     * Metodo per verificare se tutte le case sono distrutte e lo stato del
     * villaggio
     */
    private void verificaStatoVillaggio() {
        if (isDistrutto()) {
            atxStampa.append("VITTORIA! Tutte le case del villaggio sono state distrutte!\n");
        }
    }

    /**
     * Metodo per verificare se tutte le case sono distrutte
     *
     * @return true se tutte le case sono distrutte, false altrimenti
     */
    public synchronized boolean isDistrutto() {
        for (Casa casa : caseVillaggio) {
            if (casa != null && !casa.isDistrutta()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Metodo per ottenere la resistenza delle mura
     *
     * @return la resistenza attuale delle mura
     */
    public synchronized int getResistenzaMura() {
        return mura.getResistenza();
    }

    /**
     * Metodo per ottenere tutte le case del villaggio
     *
     * @return array di tutte le case del villaggio
     */
    public synchronized Casa[] getCaseVillaggio() {
        return caseVillaggio;
    }

    /**
     * Metodo per verificare se il gioco è in pausa
     *
     * @return true se il gioco è in pausa, false altrimenti
     */
    public synchronized boolean isPausa() {
        return pausa;
    }

    /**
     * Metodo per impostare lo stato di pausa del gioco
     *
     * @param pausa true per mettere in pausa, false per riprendere
     */
    public synchronized void setPausa(boolean pausa) {
        this.pausa = pausa;
    }

    /**
     * Metodo per impostare il riferimento al form principale
     *
     * @param form riferimento al form principale
     */
    public void setForm(Assedio form) {
        this.form = form;
        //cONsiglio di ChatGpt
        // nelle mura
        if (mura != null) {
            mura.setPgbMura(null, form.getLblMuro(), atxStampa);
        }

        // riferimento anche nelle case
        for (Casa casa : caseVillaggio) {
            if (casa != null) {
                casa.setForm(form);
            }
        }
    }

    /**
     * Metodo per resettare il villaggio
     */
    public void reset() {
        // Ferma il difensore se è attivo
        if (difensore != null) {
            difensore.termina();
        }

        // Reset delle mura
        if (mura != null) {
            mura.reset();
        }

        // Reset delle case
        for (Casa casa : caseVillaggio) {
            if (casa != null) {
                casa.reset();
            }
        }

        // Riavvia il difensore
        difensore = new Difensore(this);
        difensore.start();
    }

}
