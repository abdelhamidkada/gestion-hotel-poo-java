package modele;

public class Suite extends Chambre implements Imprimable {
    public static final double SUPPLEMENT_VIP = 300.0;
    public static final double SUPPLEMENT_SPA = 200.0;
    private boolean optionVIP;
    private boolean spaInclus;

    // Getters
    public boolean isOptionVIP() { return this.optionVIP; }
    public boolean isSpaInclus() { return this.spaInclus; }

    // Setters
    public void setOptionVIP(boolean optionVIP) { this.optionVIP = optionVIP; }
    public void setSpaInclus(boolean spaInclus) { this.spaInclus = spaInclus; }

    // Constructeurs
    public Suite(int numero, int capaciteMax, boolean optionVIP, boolean spaInclus) {
        super(numero, 1500, capaciteMax);
        this.optionVIP = optionVIP;
        this.spaInclus = spaInclus;
    }
    public Suite(int numero, int capaciteMax) {
        this(numero, capaciteMax, false, false);
    }
    public Suite(Suite autre) {
        super(autre);
        this.optionVIP = autre.optionVIP;
        this.spaInclus = autre.spaInclus;
    }

    // Methode abstraite
    @Override
    public double calculerTarifNuit() {
        double tarif = 1500;
        if (optionVIP) tarif += SUPPLEMENT_VIP;
        if (spaInclus) tarif += SUPPLEMENT_SPA;
        return tarif;
    }

    // Methode Imprimable
    @Override
    public String formaterFiche() {
        return ("Fiche de la suite : " + this.toString());
    }

    // toString
    @Override
    public String toString() {
        return "Suite : " + super.toString() + ", VIP : " + optionVIP + ", Spa inclus : " + spaInclus;
    }
}