import java.util.*;
import java.io.*;

public class MarsvinApp {
    private static List<Marsvin> marsvinListe = MarsvinFileHandler.læsFraFil("marsvin.txt");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int valg;
        do {
            System.out.println("\n🐹 MENU 🐹");
            System.out.println("1. Vis marsvin sorteret efter navn");
            System.out.println("2. Vis marsvin sorteret efter race");
            System.out.println("3. Vis marsvin sorteret efter foder");
            System.out.println("4. Søg efter marsvin");
            System.out.println("5. Tilføj nyt marsvin");
            System.out.println("0. Afslut");
            System.out.print("Vælg: ");
            valg = scanner.nextInt();
            scanner.nextLine(); // ryd linje

            switch (valg) {
                case 1 -> visSorteret(new ArrayList<>(marsvinListe), "navn");
                case 2 -> visSorteret(new ArrayList<>(marsvinListe), "race");
                case 3 -> visSorteret(new ArrayList<>(marsvinListe), "foder");
                case 4 -> søgMarsvin();
                case 5 -> tilføjMarsvin();
                case 0 -> System.out.println("Farvel!");
                default -> System.out.println("Ugyldigt valg!");
            }
        } while (valg != 0);
    }

    private static void visSorteret(List<Marsvin> liste, String metode) {
        switch (metode) {
            case "navn" -> Collections.sort(liste);
            case "race" -> liste.sort(new MarsvinRace());
            case "foder" -> liste.sort(new MarsvinFoder());
        }
        liste.forEach(System.out::println);
    }

    private static void søgMarsvin() {
        System.out.print("Indtast navn på marsvin: ");
        String navn = scanner.nextLine().trim().toLowerCase();
        boolean fundet = false;
        for (Marsvin m : marsvinListe) {
            if (m.getName().toLowerCase().equals(navn)) {
                System.out.println("Fundet: " + m.describe());
                fundet = true;
                break;
            }
        }
        if (!fundet) {
            System.out.println("Ingen marsvin med det navn.");
        }

    }

    private static void tilføjMarsvin() {
        System.out.print("Navn: ");
        String navn = scanner.nextLine();
        System.out.print("Race: ");
        String race = scanner.nextLine();
        System.out.print("Foder i gram pr. dag: ");
        int foder = scanner.nextInt();
        scanner.nextLine();

        Marsvin nytMarsvin = new Marsvin(navn, race, foder);
        marsvinListe.add(nytMarsvin);

        try (PrintWriter writer = new PrintWriter(new FileWriter("marsvin.txt", true))) {
            writer.println(navn + ";" + race + ";" + foder);
            System.out.println("Marsvin tilføjet og gemt.");
        } catch (IOException e) {
            System.out.println("Kunne ikke gemme til fil.");
        }
    }
}
