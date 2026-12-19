package exception;

public class CapaciteDepasseeException extends Exception {
    public CapaciteDepasseeException() {
        super("La capacité maximale de la chambre est dépassée.");
    }

    public CapaciteDepasseeException(String message) {
        super(message);
    }
}