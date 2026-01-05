package fluxControl;

public class MyInvalidParametersException extends Exception {

    public MyInvalidParametersException() {
        super("The second parameter must be higher then first.");
    }

    public MyInvalidParametersException(String message) {
        super(message);
    }
}
