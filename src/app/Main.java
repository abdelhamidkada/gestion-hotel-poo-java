package app;

import modele.*;
import exception.*;
import service.HotelService;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        HotelService service = new HotelService();

        // 1. Creation et ajout des chambres (polymorphisme sur Chambre)
        Chambre simple = new ChambreSimple(101, 1, true);
        Chambre doubleCh = new ChambreDouble(202, 2, false);
        Chambre suite = new Suite(301, 4, true, true);

        service.ajouterChambre(simple);
        service.ajouterChambre(doubleCh);
        service.ajouterChambre(suite);

        System.out.println("=== 1. Tarifs polymorphes des chambres ===");
        service.afficherTarifsPolymorphes();

        System.out.println("\n=== 2. Fiches imprimables des Suites (instanceof + Imprimable) ===");
        service.afficherFichesSuites();

        // 2. Inscription des clients (unicite garantie par HashSet sur le CIN)
        Client c1 = new Client("as14925", "Kada", "Abdelhamid", "0716100203");
        Client c2 = new Client("as14928", "Setti", "Maroua", "0612345678");
        Client doublon = new Client("AS14925", "Autre", "Nom", "0600000000");

        System.out.println("\n=== 3. Inscription des clients (HashSet) ===");
        System.out.println("Inscription c1 (" + c1.getCin() + ") : " + service.inscrireClient(c1));
        System.out.println("Inscription c2 (" + c2.getCin() + ") : " + service.inscrireClient(c2));
        System.out.println("Inscription doublon CIN (" + doublon.getCin() + ") : " + service.inscrireClient(doublon));

        // 3. Reservations via HotelService + calcul HT / TTC (Facturable)
        System.out.println("\n=== 4. Creation de reservations & Facturation HT / TTC ===");
        Reservation r1 = null;
        Reservation r2 = null;
        Reservation r3 = null;
        try {
            r1 = service.reserver(c1.getCin(), 101, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), 1);
            r2 = service.reserver(c2.getCin(), 301, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 25), 3);
            r3 = service.reserver(c1.getCin(), 202, LocalDate.of(2026, 12, 26), LocalDate.of(2026, 12, 28), 2);

            System.out.println(r1 + " | TTC=" + r1.calculerMontantTTC() + " DH");
            System.out.println(r2 + " | TTC=" + r2.calculerMontantTTC() + " DH");
            System.out.println(r3 + " | TTC=" + r3.calculerMontantTTC() + " DH");
        } catch (ChambreOccupeeException | CapaciteDepasseeException e) {
            System.out.println("Erreur metier : " + e.getMessage());
        } finally {
            System.out.println("Fin du bloc de reservation initiale.");
        }

        // 4. Demonstration du multi-catch (ChambreOccupeeException | CapaciteDepasseeException) + finally
        System.out.println("\n=== 5. Gestion des exceptions verifiees (multi-catch + finally) ===");
        try {
            // Chevauchement volontaire sur la chambre 101 (20->23 dec)
            service.reserver(c2.getCin(), 101, LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 24), 1);
        } catch (ChambreOccupeeException | CapaciteDepasseeException e) {
            System.out.println("Exception capturee (chevauchement) : " + e.getMessage());
        } finally {
            System.out.println("Verification de disponibilite terminee.");
        }

        try {
            // Depassement de capacite volontaire sur la chambre 101 (capaciteMax = 1)
            service.reserver(c2.getCin(), 101, LocalDate.of(2026, 12, 29), LocalDate.of(2026, 12, 31), 3);
        } catch (ChambreOccupeeException | CapaciteDepasseeException e) {
            System.out.println("Exception capturee (capacite) : " + e.getMessage());
        } finally {
            System.out.println("Verification de capacite terminee.");
        }

        // 5. Test chevauchement
        System.out.println("\n=== 6. Verification de chevauchement sur r1 (20->23 dec) ===");
        System.out.println("22->24 dec chevauche ? " + r1.chevauche(LocalDate.of(2026, 12, 22), LocalDate.of(2026, 12, 24)));
        System.out.println("23->25 dec chevauche ? " + r1.chevauche(LocalDate.of(2026, 12, 23), LocalDate.of(2026, 12, 25)));

        // 6. Annulation & purge par Iterator
        System.out.println("\n=== 7. Annulation & purge des reservations annulees (Iterator) ===");
        System.out.println("Avant annulation : " + c1 + " | Total reservations : " + service.getReservations().size());
        r3.annuler();
        System.out.println("Apres annulation de r3 (2 nuits) : " + c1);
        int nbPurgees = service.purgerReservationsAnnulees();
        System.out.println("Reservations purgees par Iterator : " + nbPurgees
                + " | Reservations actives restantes : " + service.getReservations().size());

        // 7. Classement des clients par nombre de nuitees (ComparateurClientNuitees)
        System.out.println("\n=== 8. Classement des clients par nuitees (decroissant) ===");
        ArrayList<Client> classement = service.classerClientsParNuitees();
        for (Client c : classement) {
            System.out.println(c);
        }

        // 8. Exception non verifiee (DateInvalideException)
        System.out.println("\n=== 9. Test DateInvalideException (non verifiee) ===");
        try {
            new Reservation(c1, simple, LocalDate.of(2026, 12, 25), LocalDate.of(2026, 12, 25), 1);
        } catch (DateInvalideException e) {
            System.out.println("Exception capturee : " + e.getMessage());
        }
    }
}
