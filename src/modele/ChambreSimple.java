package modele;

public class ChambreSimple extends Chambre {
    public static final double SUPPLEMENT_PISCINE = 50.0;
    private boolean vuePiscine;
    // Getters
    public boolean isVuePiscine() {
        return this.vuePiscine;
    }
    // Setters
    public void setVuePiscine(boolean vuePiscine) {
        this.vuePiscine = vuePiscine;
    }
    // Constructeurs
    public ChambreSimple(int numero, int capaciteMax, boolean vuePiscine) {
        super(numero, 500, capaciteMax);
        this.vuePiscine = vuePiscine;
    }
    public ChambreSimple(int numero, int capaciteMax) {
        this(numero, capaciteMax, false);
    }
    public ChambreSimple(ChambreSimple autre) {
        super(autre);
        this.vuePiscine = autre.vuePiscine;
    }
    // Methode abstraite
    @Override
    public double calculerTarifNuit() {
        double tarif = 500;
        if (vuePiscine) tarif += SUPPLEMENT_PISCINE;
        return tarif;
    }
    // toString
    @Override
    public String toString() {
        return "ChambreSimple : " + super.toString() + ", Vue piscine : " + vuePiscine;
    }
}