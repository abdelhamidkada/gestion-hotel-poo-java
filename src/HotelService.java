import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Iterator;

public class HotelService {
    private HashMap<Integer, Chambre> chambres;
    private HashSet<Client> clients;
    private ArrayList<Reservation> reservations;

    public HotelService() {
        this.chambres = new HashMap<Integer, Chambre>();
        this.clients = new HashSet<Client>();
        this.reservations = new ArrayList<Reservation>();
    }

    // Chambres
    public void ajouterChambre(Chambre c) {
        if (c == null) {
            throw new IllegalArgumentException("La chambre ne peut pas etre null.");
        }
        this.chambres.put(c.getNumero(), c);
    }

    public Chambre rechercherChambre(int numero) {
        return this.chambres.get(numero);
    }

    // Clients
    public boolean inscrireClient(Client c) {
        if (c == null) {
            throw new IllegalArgumentException("Le client ne peut pas etre null.");
        }
        return this.clients.add(c);
    }

    public Client rechercherClient(String cin) {
        if (cin == null || cin.trim().isEmpty()) {
            return null;
        }
        String cinNormalise = cin.trim().toUpperCase();
        for (Client c : this.clients) {
            if (c.getCin().equals(cinNormalise)) {
                return c;
            }
        }
        return null;
    }

    public HashSet<Client> getClients() {
        return this.clients;
    }

    public ArrayList<Reservation> getReservations() {
        return this.reservations;
    }

    // Reservations
    public Reservation reserver(String cin, int numChambre, LocalDate debut, LocalDate fin, int nbPers) {
        if (debut == null || fin == null || !fin.isAfter(debut)) {
            throw new DateInvalideException("Dates de sejour invalides : dateFin doit etre strictement apres dateDebut.");
        }

        Client client = rechercherClient(cin);
        if (client == null) {
            throw new IllegalArgumentException("Client introuvable pour le CIN : " + cin);
        }

        Chambre chambre = rechercherChambre(numChambre);
        if (chambre == null) {
            throw new IllegalArgumentException("Chambre introuvable : #" + numChambre);
        }

        // A remplacer par CapaciteDepasseeException
        if (nbPers > chambre.getCapaciteMax()) {
            throw new IllegalArgumentException("Capacite depassee pour la chambre #" + numChambre + " (max " + chambre.getCapaciteMax() + ").");
        }

        for (Reservation r : this.reservations) {
            if (!r.isAnnulee()
                    && r.getChambre().getNumero() == numChambre
                    && r.chevauche(debut, fin)) {
                // A remplacer par ChambreOccupeeException
                throw new IllegalStateException("Chambre #" + numChambre + " deja occupee sur cette periode.");
            }
        }

        Reservation nouvelle = new Reservation(client, chambre, debut, fin, nbPers);
        this.reservations.add(nouvelle);
        return nouvelle;
    }

    public int purgerReservationsAnnulees() {
        int nbSupprimees = 0;
        Iterator<Reservation> it = this.reservations.iterator();
        while (it.hasNext()) {
            Reservation r = it.next();
            if (r.isAnnulee()) {
                it.remove();
                nbSupprimees++;
            }
        }
        return nbSupprimees;
    }

    public ArrayList<Client> classerClientsParNuitees() {
        ArrayList<Client> liste = new ArrayList<Client>(this.clients);
        Collections.sort(liste, new ComparateurClientNuitees());
        return liste;
    }
}