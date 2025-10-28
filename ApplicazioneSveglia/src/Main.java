public class Main {
    public static void main(String[] args) throws InterruptedException {
        Applicazione app = new Applicazione();

        app.aggiungiSveglia("07:00", "Mattina");
        app.aggiungiSveglia("15:00", "Studio");
        app.mostraSveglie();

        app.avviaCronometro();
        Thread.sleep(2000);
        app.fermaCronometro();
        app.mostraCronometro();

        app.aggiungiTimer(5000);
        app.mostraTimer();
        app.avviaTimer(0);
    }
}