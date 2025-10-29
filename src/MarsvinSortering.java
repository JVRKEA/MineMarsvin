import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MarsvinSortering {

    public static void main(String[] args) {
        List<Marsvin> marsvinListe = MarsvinFileHandler.læsFraFil("marsvin.txt");

        // Sortér efter navn
        Collections.sort(marsvinListe);
        MarsvinFileHandler.skrivTilFile(new ArrayList<Pet>(marsvinListe), "navn.txt");

        // Sortér efter race
        marsvinListe.sort(new MarsvinRace());
        MarsvinFileHandler.skrivTilFile(new ArrayList<Pet>(marsvinListe), "race.txt");

        // Sortér efter foder
        marsvinListe.sort(new MarsvinFoder());
        MarsvinFileHandler.skrivTilFile(new ArrayList<Pet>(marsvinListe), "foder.txt");

        System.out.println("Filen er gemt!");
    }
}