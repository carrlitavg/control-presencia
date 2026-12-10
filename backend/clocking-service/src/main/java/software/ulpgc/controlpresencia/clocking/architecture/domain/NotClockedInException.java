package software.ulpgc.controlpresencia.clocking.architecture.domain;

public class NotClockedInException extends RuntimeException {
    public NotClockedInException(String message) {
        super(message);
    }
}
