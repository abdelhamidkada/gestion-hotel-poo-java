package exception;

public class ChambreOccupeeException extends Exception {
    public ChambreOccupeeException() {
        super("Cette chambre est déjà occupée.");
    }
    public ChambreOccupeeException(String message) {
        super(message);
    }
}