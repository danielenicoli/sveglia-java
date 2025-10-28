import java.util.*;

public class Applicazione {
    private ArrayList<Sveglia> sveglie = new ArrayList<>();
    private ArrayList<Timer> timer = new ArrayList<>();
    private Cronometro cronometro = new Cronometro();

    public void aggiungiSveglia(String ora, String etichetta) {
        sveglie.add(new Sveglia(ora, etichetta));
    }

    public void rimuoviSveglia(int indice) {
        sveglie.remove(indice);
    }

    public void mostraSveglie() {
        System.out.println("---- SVEGLIE ----");
        for (int i = 0; i < sveglie.size(); i++)
            System.out.println(i + ") " + sveglie.get(i));
    }

    public void aggiungiTimer(long durataMs) {
        timer.add(new Timer(durataMs));
    }

    public void avviaTimer(int i) {
        if (i >= 0 && i < timer.size()) timer.get(i).avvia();
    }

    public void fermaTimer(int i) {
        if (i >= 0 && i < timer.size()) timer.get(i).ferma();
    }

    public void mostraTimer() {
        System.out.println("---- TIMER ----");
        for (int i = 0; i < timer.size(); i++)
            System.out.println(i + ") " + timer.get(i));
    }

    public void avviaCronometro() { cronometro.avvia(); }
    public void fermaCronometro() { cronometro.ferma(); }
    public void mostraCronometro() { System.out.println(cronometro); }
}