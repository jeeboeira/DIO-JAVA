package controleFluxo;

public class ParametrosInvalidosException extends Exception {

    public ParametrosInvalidosException() {
        super("The second parameter must be higher then first.");
    }

    public ParametrosInvalidosException(String message) {
        super(message);
    }
}
