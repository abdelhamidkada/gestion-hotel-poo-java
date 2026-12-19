package modele;

public abstract class Chambre {
    private static int compteurChambres = 0;
    private int numero;
    private double tarifBase;
    private int capaciteMax;
    private boolean reservee;
    public static boolean estNumeroValide(int numero) {
        return numero >= 100;
    }
    // Getters
    public int getNumero() { return this.numero; }
    public double getTarifBase() { return this.tarifBase; }
    public int getCapaciteMax() { return this.capaciteMax; }
    public boolean isReservee() { return this.reservee; }
    public static int getCompteurChambres() { return compteurChambres; }


    // Setters
    public final void setNumero(int numero) {
        if (!estNumeroValide(numero)) {
            throw new IllegalArgumentException("Numero de chambre invalide.");
        }
        this.numero = numero;
    }
    public final void setTarifBase(double tarifBase) {
        if (tarifBase <= 0) throw new IllegalArgumentException("Le tarif doit etre positif.");
        this.tarifBase = tarifBase;
    }

    public void setCapaciteMax(int capaciteMax) {
        if (capaciteMax <= 0) throw new IllegalArgumentException("La capacite doit etre positive.");
        this.capaciteMax = capaciteMax;
    }
    public void setReservee(boolean reservee) { this.reservee = reservee; }

    // Constructeurs
    public Chambre(int numero, double tarifBase, int capaciteMax, boolean reservee) {
        setNumero(numero);
        setTarifBase(tarifBase);
        setCapaciteMax(capaciteMax);
        this.reservee = reservee;
        compteurChambres++;
    }
    public Chambre(int numero, double tarifBase, int capaciteMax) {
        this(numero, tarifBase, capaciteMax, false);
    }
    public Chambre(Chambre autre) {
        if (autre == null) throw new IllegalArgumentException("La chambre a copier ne peut pas etre null.");
        this.numero = autre.numero;
        this.tarifBase = autre.tarifBase;
        this.capaciteMax = autre.capaciteMax;
        this.reservee = autre.reservee;
        compteurChambres++;
    }

    @Override
    public String toString() {
        return "Chambre #" + numero + " [tarif=" + tarifBase + ", capacite=" + capaciteMax + ", reservee=" + reservee + "]";
    }

    // Methode abstraite
    public abstract double calculerTarifNuit();
}