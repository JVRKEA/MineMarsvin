import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MarsvinFileHandler {
    public static List<Marsvin> læsFraFil(String filnavn) {
        List<Marsvin> marsvinListe = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filnavn))) {
            String linje;
            while ((linje = reader.readLine()) != null) {
                String[] dele = linje.split(";");
                if (dele.length == 3) {
                    String navn = dele[0];
                    String race = dele[1];
                    int foder = Integer.parseInt(dele[2]);
                    marsvinListe.add(new Marsvin(navn, race, foder));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return marsvinListe;
    }
    public static void skrivTilFile(List<Pet> dyr, String filnavn) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filnavn))) {
            for (Pet pet : dyr) {
                writer.println(pet.describe());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
