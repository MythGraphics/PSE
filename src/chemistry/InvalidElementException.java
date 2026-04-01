package chemistry;

/*
 *
 * @author Martin Pröhl alias MythGraphics
 * @version 1.0.1
 *
 */

public class InvalidElementException extends Exception {

    private final static String MESSAGE = "Element ungültig oder unbekannt."; // "unbekanntes Element entdeckt! ;-)"

    public InvalidElementException() {
        super(MESSAGE);
    }

    public InvalidElementException(String s) {
        super(s);
    }

}
