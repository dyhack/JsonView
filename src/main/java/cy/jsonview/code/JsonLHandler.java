package cy.jsonview.code;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonLHandler {
    
    private Charset charset = StandardCharsets.UTF_8;
    
    public JsonLHandler() {
    }
    
    public JsonLHandler(Charset charset) {
        this.charset = charset;
    }
    
    public void setCharset(Charset charset) {
        this.charset = charset;
    }
    
    public Charset getCharset() {
        return charset;
    }
    
    public List<Object> readFromFile(String filePath) throws JsonLException, IOException {
        return readFromFile(new File(filePath));
    }
    
    public List<Object> readFromFile(File file) throws JsonLException, IOException {
        List<Object> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    Object jsonObj = JSON.parse(line, Feature.AllowSingleQuotes);
                    result.add(jsonObj);
                } catch (Exception e) {
                    throw new JsonLException("无效的JSON格式: " + e.getMessage(), lineNumber, e);
                }
            }
        }
        return result;
    }
    
    public List<Object> readFromString(String jsonlContent) throws JsonLException {
        List<Object> result = new ArrayList<>();
        String[] lines = jsonlContent.split("\n");
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                Object jsonObj = JSON.parse(line, Feature.AllowSingleQuotes);
                result.add(jsonObj);
            } catch (Exception e) {
                throw new JsonLException("无效的JSON格式: " + e.getMessage(), lineNumber, e);
            }
        }
        return result;
    }
    
    public void writeToFile(String filePath, List<?> dataList) throws JsonLException, IOException {
        writeToFile(new File(filePath), dataList);
    }
    
    public void writeToFile(File file, List<?> dataList) throws JsonLException, IOException {
        if (dataList == null) {
            throw new JsonLException("数据列表不能为null");
        }
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset))) {
            for (int i = 0; i < dataList.size(); i++) {
                Object obj = dataList.get(i);
                if (obj == null) {
                    throw new JsonLException("数据列表中包含null对象", i + 1);
                }
                try {
                    String jsonLine = JSON.toJSONString(obj);
                    writer.write(jsonLine);
                    writer.newLine();
                } catch (Exception e) {
                    throw new JsonLException("序列化JSON失败: " + e.getMessage(), i + 1, e);
                }
            }
        }
    }
    
    public String writeToString(List<?> dataList) throws JsonLException {
        if (dataList == null) {
            throw new JsonLException("数据列表不能为null");
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dataList.size(); i++) {
            Object obj = dataList.get(i);
            if (obj == null) {
                throw new JsonLException("数据列表中包含null对象", i + 1);
            }
            try {
                String jsonLine = JSON.toJSONString(obj);
                sb.append(jsonLine);
                if (i < dataList.size() - 1) {
                    sb.append("\n");
                }
            } catch (Exception e) {
                throw new JsonLException("序列化JSON失败: " + e.getMessage(), i + 1, e);
            }
        }
        return sb.toString();
    }
    
    public JSONArray readAsJSONArray(String filePath) throws JsonLException, IOException {
        List<Object> list = readFromFile(filePath);
        JSONArray array = new JSONArray();
        array.addAll(list);
        return array;
    }
    
    public JSONArray readAsJSONArray(File file) throws JsonLException, IOException {
        List<Object> list = readFromFile(file);
        JSONArray array = new JSONArray();
        array.addAll(list);
        return array;
    }
    
    public void appendToFile(String filePath, Object data) throws JsonLException, IOException {
        appendToFile(new File(filePath), data);
    }
    
    public void appendToFile(File file, Object data) throws JsonLException, IOException {
        if (data == null) {
            throw new JsonLException("追加的数据不能为null");
        }
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), charset))) {
            String jsonLine = JSON.toJSONString(data);
            writer.write(jsonLine);
            writer.newLine();
        } catch (Exception e) {
            throw new JsonLException("追加数据失败: " + e.getMessage(), e);
        }
    }
    
    public int countLines(String filePath) throws IOException {
        return countLines(new File(filePath));
    }
    
    public int countLines(File file) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    count++;
                }
            }
        }
        return count;
    }
}
