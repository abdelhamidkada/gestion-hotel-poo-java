import java.time.LocalDate;
import java.util.ArrayList;

public class TestsManuels {
    private static int total = 0;
    private static int reussis = 0;

    private static void verifier(String nomTest, boolean condition) {
        total++;
        if (condition) {
            reussis++;
            System.out.println("[OK]    " + nomTest);
        } else {
            System.out.println("[ECHEC] " + nomTest);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Controles Partie B (Abdelhamid : T8 a T14) ===");

        // T8 : creation client et unicite HashSet
        HotelService service = new HotelService();
        Client c1 = new Client("AB100", "Kada", "Abdelhamid", "0716100203");
        Client c2 = new Client("AB200", "Setti", "Marwa", "0612345678");
        Client doublon = new Client("ab100", "Autre", "Nom", "0600000000");

        boolean ajout1 = service.inscrireClient(c1);
        boolean ajout2 = service.inscrireClient(c2);
        boolean ajoutDoublon = service.inscrireClient(doublon);
        verifier("T8 - ID auto-incremente & unicite HashSet (doublon CIN refuse)",
                c2.getId() > c1.getId() && ajout1 && ajout2 && !ajoutDoublon && service.getClients().size() == 2);

        // T9 : reservation valide et calcul HT
        Chambre simple = new ChambreSimple(101, 1, true);
        service.ajouterChambre(simple);
        Reservation r1 = service.reserver("AB100", 101, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 13), 1);
        verifier("T9 - Reservation valide & calcul calculerMontantHT()",
                r1.getNbNuitees() == 3 && r1.calculerMontantHT() == 1650.0);

        // T10 : classement clients par nuitees
        Chambre suite = new Suite(301, 4, true, false);
        service.ajouterChambre(suite);
        service.reserver("AB200", 301, LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 15), 2);
        ArrayList<Client> classement = service.classerClientsParNuitees();
        verifier("T10 - Classement clients par nuitees (decroissant)",
                classement.get(0).getCin().equals("AB200") && classement.get(1).getCin().equals("AB100"));

        // T11 : annulation et purge par Iterator
        r1.annuler();
        int nbPurgees = service.purgerReservationsAnnulees();
        verifier("T11 - Annulation & purge par Iterator",
                nbPurgees == 1 && service.getReservations().size() == 1 && c1.getTotalNuitees() == 0);

        // T12 : dateFin < dateDebut
        boolean t12Ok = false;
        try {
            service.reserver("AB100", 101, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 18), 1);
        } catch (DateInvalideException e) {
            t12Ok = true;
        }
        verifier("T12 - dateFin < dateDebut leve DateInvalideException", t12Ok);

        // T13 : sejour de 0 nuit
        boolean t13Ok = false;
        try {
            service.reserver("AB100", 101, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 20), 1);
        } catch (DateInvalideException e) {
            t13Ok = true;
        }
        verifier("T13 - Sejour de 0 nuit leve DateInvalideException", t13Ok);

        // T14 : deux reservations consecutives
        boolean t14Ok = false;
        try {
            service.reserver("AB100", 101, LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), 1);
            service.reserver("AB200", 101, LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 8), 1);
            t14Ok = true;
        } catch (RuntimeException e) {
            t14Ok = false;
        }
        verifier("T14 - Deux reservations consecutives (dFin1 == dDebut2) sans conflit", t14Ok);

        System.out.println("\nBilan Partie B : " + reussis + " / " + total + " controles OK.");
    }
}