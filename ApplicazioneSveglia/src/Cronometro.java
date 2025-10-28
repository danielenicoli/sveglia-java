public class Cronometro {
    private long tempoTrascorso;
    private boolean avviato;
    private long inizio;

    public Cronometro() {
        tempoTrascorso = 0;
        avviato = false;
    }

    public void avvia() {
        if (!avviato) {
            avviato = true;
            inizio = System.currentTimeMillis();
        }
    }

    public void ferma() {
        if (avviato) {
            tempoTrascorso += System.currentTimeMillis() - inizio;
            avviato = false;
        }
    }

    public long getTempoTrascorso() {
        return avviato ? tempoTrascorso + (System.currentTimeMillis() - inizio) : tempoTrascorso;
    }

    @Override
    public String toString() {
        return "Tempo trascorso: " + getTempoTrascorso() / 1000 + " secondi";
    }
}