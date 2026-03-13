package cy.jsonview.code;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.Feature;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.StringUtils;

public class JsonLUtils {

    private static final Feature[] PARSE_FEATURES = {
        Feature.AllowSingleQuotes,
        Feature.AllowUnQuotedFieldNames,
        Feature.AllowArbitraryCommas,
        Feature.IgnoreNotMatch
    };

    public static List<Object> readJsonL(File file) throws JsonLException, IOException {
        return readJsonL(file, "UTF-8");
    }

    public static List<Object> readJsonL(File file, String encoding) throws JsonLException, IOException {
        List<Object> result = new ArrayList<>();
        BufferedReader reader = null;
        try {
            InputStreamReader isr = new InputStreamReader(new FileInputStream(file), encoding);
            reader = new BufferedReader(isr);
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (StringUtils.isBlank(line)) {
                    continue;
                }
                try {
                    Object obj = JSON.parse(line.trim(), PARSE_FEATURES);
                    result.add(obj);
                } catch (JSONException e) {
                    throw new JsonLException("Invalid JSON at line " + lineNumber + ": " + line, e, lineNumber);
                }
            }
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                }
            }
        }
        return result;
    }

    public static void writeJsonL(List<Object> dataList, File file) throws IOException {
        writeJsonL(dataList, file, "UTF-8");
    }

    public static void writeJsonL(List<Object> dataList, File file, String encoding) throws IOException {
        BufferedWriter writer = null;
        try {
            OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(file), encoding);
            writer = new BufferedWriter(osw);
            for (int i = 0; i < dataList.size(); i++) {
                Object data = dataList.get(i);
                String jsonLine = JSON.toJSONString(data);
                writer.write(jsonLine);
                if (i < dataList.size() - 1) {
                    writer.newLine();
                }
            }
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                }
            }
        }
    }

    public static JsonLValidationResult validateJsonL(File file) {
        return validateJsonL(file, "UTF-8");
    }

    public static JsonLValidationResult validateJsonL(File file, String encoding) {
        JsonLValidationResult result = new JsonLValidationResult();
        BufferedReader reader = null;
        try {
            InputStreamReader isr = new InputStreamReader(new FileInputStream(file), encoding);
            reader = new BufferedReader(isr);
            String line;
            int lineNumber = 0;
            int validCount = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (StringUtils.isBlank(line)) {
                    continue;
                }
                try {
                    JSON.parse(line.trim(), PARSE_FEATURES);
                    validCount++;
                } catch (JSONException e) {
                    result.addError(lineNumber, "Invalid JSON: " + e.getMessage());
                }
            }
            result.setTotalLines(lineNumber);
            result.setValidLines(validCount);
            result.setValid(result.getErrors().isEmpty());
        } catch (IOException e) {
            result.setValid(false);
            result.addError(0, "IO error: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                }
            }
        }
        return result;
    }

    public static JsonLValidationResult validateJsonLString(String content) {
        JsonLValidationResult result = new JsonLValidationResult();
        if (StringUtils.isBlank(content)) {
            result.setTotalLines(0);
            result.setValidLines(0);
            result.setValid(true);
            return result;
        }
        String[] lines = content.split("\\r?\\n");
        int lineNumber = 0;
        int validCount = 0;
        for (String line : lines) {
            lineNumber++;
            if (StringUtils.isBlank(line)) {
                continue;
            }
            try {
                JSON.parse(line.trim(), PARSE_FEATURES);
                validCount++;
            } catch (JSONException e) {
                result.addError(lineNumber, "Invalid JSON: " + e.getMessage());
            }
        }
        result.setTotalLines(lineNumber);
        result.setValidLines(validCount);
        result.setValid(result.getErrors().isEmpty());
        return result;
    }

    public static String toJsonLString(List<Object> dataList) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dataList.size(); i++) {
            Object data = dataList.get(i);
            String jsonLine = JSON.toJSONString(data);
            sb.append(jsonLine);
            if (i < dataList.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public static List<Object> fromJsonLString(String content) throws JsonLException {
        List<Object> result = new ArrayList<>();
        if (StringUtils.isBlank(content)) {
            return result;
        }
        String[] lines = content.split("\\r?\\n");
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            if (StringUtils.isBlank(line)) {
                continue;
            }
            try {
                Object obj = JSON.parse(line.trim(), PARSE_FEATURES);
                result.add(obj);
            } catch (JSONException e) {
                throw new JsonLException("Invalid JSON at line " + lineNumber + ": " + line, e, lineNumber);
            }
        }
        return result;
    }
}
