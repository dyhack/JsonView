package cy.jsonview.code;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonLValidator {
    
    public static class ValidationResult {
        private boolean valid;
        private int totalLines;
        private int validLines;
        private List<ValidationError> errors;
        
        public ValidationResult() {
            this.errors = new ArrayList<>();
        }
        
        public boolean isValid() {
            return valid;
        }
        
        public void setValid(boolean valid) {
            this.valid = valid;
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
        
        public List<ValidationError> getErrors() {
            return errors;
        }
        
        public void addError(ValidationError error) {
            this.errors.add(error);
        }
        
        public String getSummary() {
            StringBuilder sb = new StringBuilder();
            sb.append("验证结果: ").append(valid ? "通过" : "失败").append("\n");
            sb.append("总行数: ").append(totalLines).append("\n");
            sb.append("有效行数: ").append(validLines).append("\n");
            sb.append("错误数: ").append(errors.size());
            if (!errors.isEmpty()) {
                sb.append("\n\n错误详情:");
                for (ValidationError error : errors) {
                    sb.append("\n").append(error.toString());
                }
            }
            return sb.toString();
        }
    }
    
    public static class ValidationError {
        private int lineNumber;
        private String lineContent;
        private String errorMessage;
        
        public ValidationError(int lineNumber, String lineContent, String errorMessage) {
            this.lineNumber = lineNumber;
            this.lineContent = lineContent;
            this.errorMessage = errorMessage;
        }
        
        public int getLineNumber() {
            return lineNumber;
        }
        
        public String getLineContent() {
            return lineContent;
        }
        
        public String getErrorMessage() {
            return errorMessage;
        }
        
        @Override
        public String toString() {
            return "行 " + lineNumber + ": " + errorMessage + 
                   (lineContent != null && lineContent.length() > 0 ? 
                    "\n  内容: " + (lineContent.length() > 100 ? lineContent.substring(0, 100) + "..." : lineContent) : "");
        }
    }
    
    private Charset charset = StandardCharsets.UTF_8;
    private int maxErrorCount = 100;
    
    public JsonLValidator() {
    }
    
    public JsonLValidator(Charset charset) {
        this.charset = charset;
    }
    
    public void setCharset(Charset charset) {
        this.charset = charset;
    }
    
    public Charset getCharset() {
        return charset;
    }
    
    public void setMaxErrorCount(int maxErrorCount) {
        this.maxErrorCount = maxErrorCount;
    }
    
    public int getMaxErrorCount() {
        return maxErrorCount;
    }
    
    public ValidationResult validateFile(String filePath) throws IOException {
        return validateFile(new File(filePath));
    }
    
    public ValidationResult validateFile(File file) throws IOException {
        ValidationResult result = new ValidationResult();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                result.setTotalLines(lineNumber);
                
                String trimmedLine = line.trim();
                if (trimmedLine.isEmpty()) {
                    continue;
                }
                
                if (result.getErrors().size() >= maxErrorCount) {
                    result.addError(new ValidationError(lineNumber, trimmedLine, "已达到最大错误数限制，停止验证"));
                    break;
                }
                
                try {
                    JSON.parse(trimmedLine, Feature.AllowSingleQuotes);
                    result.setValidLines(result.getValidLines() + 1);
                } catch (Exception e) {
                    result.addError(new ValidationError(lineNumber, trimmedLine, "无效的JSON: " + e.getMessage()));
                }
            }
        }
        
        result.setValid(result.getErrors().isEmpty());
        return result;
    }
    
    public ValidationResult validateString(String jsonlContent) {
        ValidationResult result = new ValidationResult();
        String[] lines = jsonlContent.split("\n");
        int lineNumber = 0;
        
        for (String line : lines) {
            lineNumber++;
            result.setTotalLines(lineNumber);
            
            String trimmedLine = line.trim();
            if (trimmedLine.isEmpty()) {
                continue;
            }
            
            if (result.getErrors().size() >= maxErrorCount) {
                result.addError(new ValidationError(lineNumber, trimmedLine, "已达到最大错误数限制，停止验证"));
                break;
            }
            
            try {
                JSON.parse(trimmedLine, Feature.AllowSingleQuotes);
                result.setValidLines(result.getValidLines() + 1);
            } catch (Exception e) {
                result.addError(new ValidationError(lineNumber, trimmedLine, "无效的JSON: " + e.getMessage()));
            }
        }
        
        result.setValid(result.getErrors().isEmpty());
        return result;
    }
    
    public static boolean isValidJsonLFile(String filePath) throws IOException {
        return isValidJsonLFile(new File(filePath));
    }
    
    public static boolean isValidJsonLFile(File file) throws IOException {
        JsonLValidator validator = new JsonLValidator();
        ValidationResult result = validator.validateFile(file);
        return result.isValid();
    }
    
    public static boolean isValidJsonLString(String jsonlContent) {
        JsonLValidator validator = new JsonLValidator();
        ValidationResult result = validator.validateString(jsonlContent);
        return result.isValid();
    }
    
    public static boolean isValidJsonLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            return false;
        }
        try {
            JSON.parse(line.trim(), Feature.AllowSingleQuotes);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
