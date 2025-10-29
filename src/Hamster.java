public class Hamster implements Pet {
    private String navn;
    private String farve;
    private int foder; // gram pr. dag

    public Hamster(String navn, String farve, int foder) {
        this.navn = navn;
        this.farve = farve;
        this.foder = foder;
    }

    public String getName() {
        return navn;
    }

    public int getDailyFood() {
        return foder;
    }

    public String describe() {
        return "Hamster: " + navn + ", Farve: " + farve + ", Foder: " + foder + "g/dag";
    }

    @Override
    public String toString() {
        return describe();
    }
}
