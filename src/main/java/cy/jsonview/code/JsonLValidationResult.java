package cy.jsonview.code;

import java.util.ArrayList;
import java.util.List;

public class JsonLValidationResult {

    private boolean isValid;
    private int totalLines;
    private int validLines;
    private List<ValidationError> errors;

    public JsonLValidationResult() {
        this.errors = new ArrayList<>();
        this.isValid = true;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public int getTotalLines() {
        return totalLines;
    }

    public void setTotalLines(int totalLines) {
        this.totalLines = totalLines;
    }

    public int getValidLines() {
        return validLines;
    }

    public void setValidLines(int validLines) {
        this.validLines = validLines;
    }

    public int getInvalidLines() {
        return totalLines - validLines;
    }

    public List<ValidationError> getErrors() {
        return errors;
    }

    public void setErrors(List<ValidationError> errors) {
        this.errors = errors;
    }

    public void addError(int lineNumber, String message) {
        this.errors.add(new ValidationError(lineNumber, message));
        this.isValid = false;
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public static class ValidationError {

        private int lineNumber;
        private String message;

        public ValidationError(int lineNumber, String message) {
            this.lineNumber = lineNumber;
            this.message = message;
        }

        public int getLineNumber() {
            return lineNumber;
        }

        public void setLineNumber(int lineNumber) {
            this.lineNumber = lineNumber;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        @Override
        public String toString() {
            return "Line " + lineNumber + ": " + message;
        }
    }
}
