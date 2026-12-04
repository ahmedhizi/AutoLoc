package tn.esprit.autoloc.exception;

public class MultiCoicesException extends RuntimeException {
    public MultiCoicesException(String ressource, String field , String value) {
        super(ressource + " Trouvé plusieurs fois avec" + field + " ' " + value + " '");
    }
}
