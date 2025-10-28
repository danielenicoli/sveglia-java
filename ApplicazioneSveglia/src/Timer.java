public class Timer {
    private long durata;
    private long tempoRimanente;
    private boolean attivo;

    public Timer(long durata) {
        this.durata = durata;
        this.tempoRimanente = durata;
        this.attivo = false;
    }

    // Non è necessario comprendere il funzionamento di questo metodo
    public void avvia() {
        if (!attivo) {
            attivo = true;
            new Thread(() -> {
                try {
                    while (tempoRimanente > 0 && attivo) {
                        Thread.sleep(1000);
                        tempoRimanente -= 1000;
                    }
                    if (tempoRimanente <= 0) {
                        System.out.println("Timer terminato!");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }

    public void ferma() { attivo = false; }

    @Override
    public String toString() {
        return "Timer: " + (tempoRimanente / 1000) + " secondi rimanenti";
    }
}
