import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        // Clients
        Client c1 = new Client("as14925", "Kada", "Abdelhamid", "0716100203");
        Client c2 = new Client("as14928", "Setti", "Marwa", "0612345678");

        // Chambres
        Chambre simple = new ChambreSimple(101, 1, true);
        Chambre doubleCh = new ChambreDouble(202, 2, false);
        Chambre suite = new Suite(301, 4, true, true);

        // Reservations
        Reservation r1 = new Reservation(c1, simple, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), 1);
        Reservation r2 = new Reservation(c2, suite, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 25), 3);
        Reservation r3 = new Reservation(c1, doubleCh, LocalDate.of(2026, 12, 26), LocalDate.of(2026, 12, 28), 2);

        System.out.println("=== Reservations ===");
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        // Test chevauchement
        System.out.println("\n=== Test chevauchement sur r1 (20->23 dec) ===");
        System.out.println("22->24 dec chevauche ? " + r1.chevauche(LocalDate.of(2026, 12, 22), LocalDate.of(2026, 12, 24)));
        System.out.println("23->25 dec chevauche ? " + r1.chevauche(LocalDate.of(2026, 12, 23), LocalDate.of(2026, 12, 25)));

        // Test annulation
        System.out.println("\n=== Test annulation ===");
        System.out.println("Avant annulation : " + c1);
        r3.annuler();
        System.out.println("Apres annulation de r3 (2 nuits) : " + c1);

        // Classement par nuitees
        ArrayList<Client> listeClients = new ArrayList<Client>();
        listeClients.add(c1);
        listeClients.add(c2);
        Collections.sort(listeClients, new ComparateurClientNuitees());

        System.out.println("\n=== Classement clients par nuitees ===");
        for (Client c : listeClients) {
            System.out.println(c);
        }

        // Test dates invalides
        System.out.println("\n=== Test DateInvalideException ===");
        try {
            new Reservation(c1, simple, LocalDate.of(2026, 12, 25), LocalDate.of(2026, 12, 25), 1);
        } catch (DateInvalideException e) {
            System.out.println("Erreur capturee : " + e.getMessage());
        }
    }
}