package modele;

public class ChambreDouble extends Chambre {
    private boolean litSepare;
    // Getter
    public boolean isLitSepare() {
        return this.litSepare;
    }
    // Setter
    public void setLitSepare(boolean litSepare) {
        this.litSepare = litSepare;
    }
    // Constructeurs
    public ChambreDouble(int numero, int capaciteMax, boolean litSepare) {
        super(numero, 900, capaciteMax);
        this.litSepare = litSepare;
    }
    public ChambreDouble(int numero, int capaciteMax) {
        this(numero, capaciteMax, false);
    }
    public ChambreDouble(ChambreDouble autre) {
        super(autre);
        this.litSepare = autre.litSepare;
    }
    // Methode abstraite
    @Override
    public double calculerTarifNuit() {
        return 900;
    }
    // toString
    @Override
    public String toString() {
        return "ChambreDouble : " + super.toString() + ", Lit separe : " + litSepare;
    }
}