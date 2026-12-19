package modele;

public interface Facturable {
    double TAUX_TVA = 0.20;
    double calculerMontantHT();

    default double calculerMontantTTC() {
        return calculerMontantHT() * (1 + TAUX_TVA);
    }
}