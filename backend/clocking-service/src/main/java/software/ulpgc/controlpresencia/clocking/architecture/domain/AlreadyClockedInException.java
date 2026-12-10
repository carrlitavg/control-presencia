package software.ulpgc.controlpresencia.clocking.architecture.domain;

public class AlreadyClockedInException extends RuntimeException {
    public AlreadyClockedInException(String message) {
        super(message);
    }
}
