package cy.jsonview.code;

public class JsonLException extends Exception {

    private int lineNumber;

    public JsonLException(String message) {
        super(message);
        this.lineNumber = -1;
    }

    public JsonLException(String message, Throwable cause) {
        super(message, cause);
        this.lineNumber = -1;
    }

    public JsonLException(String message, int lineNumber) {
        super(message);
        this.lineNumber = lineNumber;
    }

    public JsonLException(String message, Throwable cause, int lineNumber) {
        super(message, cause);
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }

    public void setLineNumber(int lineNumber) {
        this.lineNumber = lineNumber;
    }
}
