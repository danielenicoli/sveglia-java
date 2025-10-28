public class Sveglia {
    private String ora;
    private String etichetta;
    private boolean attiva;

    public Sveglia(String ora, String etichetta) {
        this.ora = ora;
        this.etichetta = etichetta;
        this.attiva = true;
    }

    public String getOra() { return ora; }
    public String getEtichetta() { return etichetta; }
    public boolean isAttiva() { return attiva; }

    public void attiva() { attiva = true; }
    public void disattiva() { attiva = false; }

    @Override
    public String toString() {
        return (attiva ? "[ON] " : "[OFF] ") + ora + " - " + etichetta;
    }
}