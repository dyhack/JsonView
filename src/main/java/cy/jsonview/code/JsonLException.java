package cy.jsonview.code;

public class JsonLException extends Exception {
    private int lineNumber = -1;
    
    public JsonLException(String message) {
        super(message);
    }
    
    public JsonLException(String message, int lineNumber) {
        super(message);
        this.lineNumber = lineNumber;
    }
    
    public JsonLException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public JsonLException(String message, int lineNumber, Throwable cause) {
        super(message, cause);
        this.lineNumber = lineNumber;
    }
    
    public int getLineNumber() {
        return lineNumber;
    }
    
    @Override
    public String getMessage() {
        if (lineNumber > 0) {
            return "行 " + lineNumber + ": " + super.getMessage();
        }
        return super.getMessage();
    }
}
