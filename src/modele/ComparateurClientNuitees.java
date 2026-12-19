package modele;

import java.util.Comparator;

public class ComparateurClientNuitees implements Comparator<Client> {
    @Override
    public int compare(Client c1, Client c2) {
        if (c1 == null || c2 == null) {
            throw new IllegalArgumentException("Impossible de comparer un client null.");
        }
        int cmp = Integer.compare(c2.getTotalNuitees(), c1.getTotalNuitees());
        if (cmp != 0) {
            return cmp;
        }
        return c1.compareTo(c2);
    }
}