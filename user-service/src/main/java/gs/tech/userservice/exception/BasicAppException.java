package gs.tech.userservice.exception;

public class BasicAppException extends RuntimeException {

    public BasicAppException(String text) {
        super(text, null, false, false);
    }

    public String displayMessage() {
        return "Basic app exception";
    }
}