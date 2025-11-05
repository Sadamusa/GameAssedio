/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gameassedio;

import java.util.Random;

public class Difensore extends Thread {
    private Villaggio villaggio;
    private boolean attivo = true; // Controlla se il thread è attivo (Sennò crasha)

    public Difensore(Villaggio villaggio) {
        this.villaggio = villaggio;
    }

    @Override
    public void run() {
        Random rand = new Random();

        while (attivo) {
            try {
                // Attende un tempo casuale tra 3 e 5 secondi
                Thread.sleep((rand.nextInt(3) + 3) * 1000);

                // Se il villaggio è distrutto, smette di curare
                if (villaggio.isDistrutto()) {
                    //Debug
                    System.out.println("Difensore: tutte le case sono distrutte, mi fermo.");
                    break;
                }

                // Sceglie una casa da curare
                Casa casaDaCurare = scegliCasaDaCurare();
                if (casaDaCurare != null) {
                    // Cura di 20 HP, con 20% di probabilità di curare 40 HP
                    int cura = (rand.nextInt(100) < 20) ? 40 : 20;  //ChatGPT
                    curaCasa(casaDaCurare, cura);
                }

            } catch (InterruptedException e) {
                System.out.println("Difensore interrotto!");
                break;
            }
        }
    }

    /**
     * Sceglie una casa casuale che non sia distrutta
     * @return Casa da curare, o null se tutte sono distrutte sennò non funziona
     */
    private Casa scegliCasaDaCurare() {
        Casa[] caseVillaggio = villaggio.getCaseVillaggio();
        Casa casaSelezionata = null;
        Random rand = new Random();
        int tentativi = 10; // Limite per evitare loop infiniti che dopo crasha

        while (tentativi > 0) {
            Casa candidata = caseVillaggio[rand.nextInt(caseVillaggio.length)];
            if (!candidata.isDistrutta()) {
                casaSelezionata = candidata;
                break;
            }
            tentativi--;
        }
        return casaSelezionata;
    }

    /**
     * Cura una casa di un certo ammontare
     * @param casa Casa da curare
     * @param quantita Punti vita da ripristinare
     */
    private void curaCasa(Casa casa, int quantita) {
        casa.cura(quantita);
        //Debug
        System.out.println("Difensore ha curato " + casa.getNomeCasa() + " di " + quantita + " HP.");
    }

    /**
     * Ferma il thread
     */
    public void termina() {
        attivo = false;
        this.interrupt(); //Ho usanto l'interrupt anche se non è molto attenfibile ma non sapevo che altro usare
    }
}
