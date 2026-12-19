package modele;

import exception.DateInvalideException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reservation implements Facturable {
    private static int compteurId = 0;
    private int id;
    private Client client;
    private Chambre chambre;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int nbPersonnes;
    private boolean annulee;

    // Constructeurs
    public Reservation(Client client, Chambre chambre, LocalDate dateDebut, LocalDate dateFin, int nbPersonnes) {
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas etre null.");
        }
        if (chambre == null) {
            throw new IllegalArgumentException("La chambre ne peut pas etre null.");
        }
        if (dateDebut == null || dateFin == null || !dateFin.isAfter(dateDebut)) {
            throw new DateInvalideException("Dates de sejour invalides : dateFin doit etre strictement apres dateDebut.");
        }
        if (nbPersonnes <= 0) {
            throw new IllegalArgumentException("Le nombre de personnes doit etre positif.");
        }
        if (nbPersonnes > chambre.getCapaciteMax()) {
            throw new IllegalArgumentException("Capacite depassee : max " + chambre.getCapaciteMax() + " personnes.");
        }

        this.id = ++compteurId;
        this.client = client;
        this.chambre = chambre;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbPersonnes = nbPersonnes;
        this.annulee = false;
        this.client.ajouterNuitees(getNbNuitees());
    }

    // Constructeur de copie
    public Reservation(Reservation autre) {
        if (autre == null) {
            throw new IllegalArgumentException("La reservation a copier ne peut pas etre null.");
        }
        this.id = autre.id;
        this.client = autre.client;
        this.chambre = autre.chambre;
        this.dateDebut = autre.dateDebut;
        this.dateFin = autre.dateFin;
        this.nbPersonnes = autre.nbPersonnes;
        this.annulee = autre.annulee;
    }

    // Getters
    public int getId() { return this.id; }
    public Client getClient() { return this.client; }
    public Chambre getChambre() { return this.chambre; }
    public LocalDate getDateDebut() { return this.dateDebut; }
    public LocalDate getDateFin() { return this.dateFin; }
    public int getNbPersonnes() { return this.nbPersonnes; }
    public boolean isAnnulee() { return this.annulee; }

    public int getNbNuitees() {
        return (int) ChronoUnit.DAYS.between(this.dateDebut, this.dateFin);
    }

    @Override
    public double calculerMontantHT() {
        return getNbNuitees() * this.chambre.calculerTarifNuit();
    }

    public boolean chevauche(LocalDate d1, LocalDate d2) {
        if (d1 == null || d2 == null || !d2.isAfter(d1)) {
            throw new DateInvalideException("Dates invalides pour verifier le chevauchement.");
        }
        return this.dateDebut.isBefore(d2) && d1.isBefore(this.dateFin);
    }

    public void annuler() {
        if (!this.annulee) {
            this.annulee = true;
            this.client.ajouterNuitees(-getNbNuitees());
        }
    }

    @Override
    public String toString() {
        return "Reservation #" + id
                + " [client=" + client.getCin()
                + ", chambre=#" + chambre.getNumero()
                + ", du " + dateDebut + " au " + dateFin
                + " (" + getNbNuitees() + " nuits)"
                + ", personnes=" + nbPersonnes
                + ", montantHT=" + calculerMontantHT()
                + ", annulee=" + annulee + "]";
    }
}