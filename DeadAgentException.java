// Custom Exception untuk kondisi Agent mati
public class DeadAgentException extends Exception {

    // Constructor dengan pesan error
    public DeadAgentException(String message) {
        super(message);
    }
}