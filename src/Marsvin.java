public class Marsvin implements Pet, Comparable<Marsvin> {
    private String navn;
    private String race;
    private int foder;

    public Marsvin(String navn, String race, int foder) {
        this.navn = navn;
        this.race = race;
        this.foder = foder;
    }

    public String getName() {
        return navn;
    }

    public String getRace() {
        return race;
    }

    public int getDailyFood() {
        return foder;
    }

    public String describe() {
        return "Marsvin: " + navn + ", Race: " + race + ", Foder: " + foder + "g/dag";
    }

    @Override
    public int compareTo(Marsvin andetMarsvin) {
        return this.navn.compareToIgnoreCase(andetMarsvin.navn);
    }

    @Override
    public String toString() {
        return describe();
    }
}