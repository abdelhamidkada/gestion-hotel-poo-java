package app;

import modele.*;
import exception.*;
import service.HotelService;
public class TestChambre {
    public static void main(String[] args) {
        // Chambre Simple
        ChambreSimple simple1 = new ChambreSimple(101, 1, false);
        ChambreSimple simple2 = new ChambreSimple(102, 1, true);

        // Chambre Double
        ChambreDouble double1 = new ChambreDouble(201, 2, false);
        ChambreDouble double2 = new ChambreDouble(202, 2, true);

        // Suite
        Suite suite1 = new Suite(301, 4, false, false);
        Suite suite2 = new Suite(302, 4, true, true);

        // Affichage et tarifs
        System.out.println("===== CHAMBRES SIMPLES =====");
        System.out.println(simple1);
        System.out.println("Tarif : " + simple1.calculerTarifNuit() + " DH");
        System.out.println(simple2);
        System.out.println("Tarif : " + simple2.calculerTarifNuit() + " DH");

        System.out.println("\n===== CHAMBRES DOUBLES =====");
        System.out.println(double1);
        System.out.println("Tarif : " + double1.calculerTarifNuit() + " DH");
        System.out.println(double2);
        System.out.println("Tarif : " + double2.calculerTarifNuit() + " DH");

        System.out.println("\n===== SUITES =====");
        System.out.println(suite1);
        System.out.println("Tarif : " + suite1.calculerTarifNuit() + " DH");
        System.out.println(suite2);
        System.out.println("Tarif : " + suite2.calculerTarifNuit() + " DH");

        // Test du compteur
        System.out.println("\nNombre total de chambres : " + Chambre.getCompteurChambres());
    }
}