package app;

import modele.*;
import exception.*;
import service.HotelService;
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

    public static void main(String[] args)
            throws ChambreOccupeeException, CapaciteDepasseeException {

        System.out.println("=== Controles Partie A (Maroua : T1 a T7) ===");

        // T1 : Creation et polymorphisme
        Chambre[] chambres = {
                new ChambreSimple(101, 2, false),
                new ChambreDouble(201, 3, false),
                new Suite(301, 4, false, false)
        };

        verifier("T1 - Creation et tarifs polymorphes",
                chambres[0].calculerTarifNuit() == 500
                        && chambres[1].calculerTarifNuit() == 900
                        && chambres[2].calculerTarifNuit() == 1500);

        // T2 : Constructeur de copie
        ChambreSimple originale = new ChambreSimple(102, 2, true);
        ChambreSimple copie = new ChambreSimple(originale);
        copie.setCapaciteMax(3);

        verifier("T2 - Constructeur de copie et independance",
                originale.getCapaciteMax() == 2
                        && copie.getCapaciteMax() == 3);

        // T3 : Interface Imprimable et downcasting
        Chambre chambre = new Suite(302, 4, true, false);
        boolean t3Ok = false;

        if (chambre instanceof Suite) {
            Suite s = (Suite) chambre;
            Imprimable imprimable = s;
            t3Ok = imprimable.formaterFiche() != null;
        }

        verifier("T3 - Imprimable et instanceof", t3Ok);

        // T4 : Tarif negatif
        boolean t4Ok = false;

        try {
            ChambreSimple c = new ChambreSimple(105, 2, false);
            c.setTarifBase(-100);
        } catch (IllegalArgumentException e) {
            t4Ok = true;
        }

        verifier("T4 - Tarif negatif refuse", t4Ok);

        // T5 : Capacite depassee
        HotelService serviceA = new HotelService();
        Client client = new Client("TEST01", "Nom", "Prenom", "0600000000");
        serviceA.inscrireClient(client);
        serviceA.ajouterChambre(new ChambreSimple(103, 2));

        boolean t5Ok = false;
        try {
            serviceA.reserver("TEST01", 103,
                    LocalDate.of(2026, 12, 20),
                    LocalDate.of(2026, 12, 22), 3);
        } catch (CapaciteDepasseeException e) {
            t5Ok = true;
        } catch (ChambreOccupeeException e) {
            // Ce n'est pas l'exception attendue.
        }
        verifier("T5 - Capacite depassee", t5Ok);

        // T6 : Chevauchement des dates
        serviceA.ajouterChambre(new ChambreSimple(104, 2));
        serviceA.reserver("TEST01", 104,
                LocalDate.of(2026, 12, 20),
                LocalDate.of(2026, 12, 25), 1);
        boolean t6Ok = false;
        try {
            serviceA.reserver("TEST01", 104,
                    LocalDate.of(2026, 12, 23),
                    LocalDate.of(2026, 12, 27), 1);
        } catch (ChambreOccupeeException e) {
            t6Ok = true;
        } catch (CapaciteDepasseeException e) {
            // Ce n'est pas l'exception attendue.
        }
        verifier("T6 - Chevauchement des dates", t6Ok);

        // T7 : Numero limite
        boolean t71k = false;
        try {
            new ChambreSimple(99, 2);
        } catch (IllegalArgumentException e) {
            t71k = true;
        }
        verifier("T71 - Numero 99 refuse", t71k);
        boolean t72k = Chambre.estNumeroValide(100);
        verifier("T72 - Numero 100 accepte", t72k);

        System.out.println("\nBilan Partie A : " + reussis + " / " + total + " controles OK.");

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

        System.out.println("\nBilan global : " + reussis + " / " + total + " controles OK.");
    }
}